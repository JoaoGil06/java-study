// Checks each step of the exercise. It only reads: run it as often as you want.

Path root = Path.of("..", "..", "..", "git-equipa").toAbsolutePath().normalize();
Path server = root.resolve("server.git");
Path shop = root.resolve("shop");
List<String> problems = new ArrayList<>();

void main() throws Exception {
    if (!Files.exists(shop)) {
        IO.println("Run Setup.java first.");
        return;
    }
    String base = commitWith("Add shipping rules");
    String rita = commitWith("Lower free shipping to 40");
    String cost = "feature/new-cost";
    String wrap = "feature/gift-wrap";

    // Step 1
    boolean costOnServer = exists(server, cost);
    need(costOnServer, "the server has no branch " + cost);
    if (costOnServer) {
        boolean found = false;
        for (String commit : lines(server, "rev-list", "--no-merges", cost, "^" + base, "^" + rita)) {
            String text = git(server, "show", commit + ":Shipping.java");
            found = found || (has(text, "COST", 5) && has(text, "FREE_FROM", 50));
        }
        need(found, "no commit of yours that only changes COST to 5");
    }
    report(1);

    // Step 2
    if (costOnServer) {
        String text = git(server, "show", cost + ":Shipping.java");
        need(contains(server, cost, rita), "the branch on the server does not have the commit of Rita");
        need(!lines(server, "rev-list", "--merges", cost).isEmpty(), "there is no merge commit in the branch");
        need(!text.contains("<<<<<<<") && !text.contains("=======") && !text.contains(">>>>>>>"), "conflict markers left in Shipping.java");
        need(has(text, "FREE_FROM", 40), "FREE_FROM should be 40");
        need(has(text, "COST", 5), "COST should be 5");
    } else {
        need(false, "do step 1 first");
    }
    report(2);

    // Step 3
    need(costOnServer && !id(server, "main").equals(rita) && id(server, "main").equals(id(server, cost)),
            "main on the server is not at the last commit of " + cost);
    need(id(shop, "main").equals(id(server, "main")), "your main and the main of the server are different");
    report(3);

    // Step 4
    if (exists(server, wrap)) {
        need(!id(server, "main").equals(rita) && contains(server, wrap, id(server, "main")), "the branch does not start at the last commit of main");
        need(lines(server, "rev-list", "--merges", "main.." + wrap).isEmpty(), "there is a merge commit: the history should be a straight line");
        need(lines(server, "log", "--reverse", "--format=%s", "main.." + wrap)
                .equals(List.of("Add gift wrap cost", "Limit gift message length")), "the branch should have your 2 commits on top of main, with the same messages");
    } else {
        need(false, "the server has no branch " + wrap);
    }
    need(git(shop, "status", "--porcelain").isBlank(), "git status is not clean");
    report(4);
}

void need(boolean ok, String problem) {
    if (!ok) {
        problems.add(problem);
    }
}

void report(int step) {
    IO.println("Step " + step + ": " + (problems.isEmpty() ? "OK" : "not yet"));
    for (String problem : problems) {
        IO.println("   - " + problem);
    }
    problems.clear();
}

boolean has(String text, String name, int value) {
    return text.lines().anyMatch(line -> line.matches(".*\\b" + name + "\\s*=\\s*" + value + "\\s*;.*"));
}

String commitWith(String message) throws Exception {
    return lines(server, "log", "main", "--format=%H", "--grep=^" + message + "$").getFirst();
}

boolean exists(Path repo, String branch) throws Exception {
    return !git(repo, "branch", "--list", branch).isBlank();
}

boolean contains(Path repo, String branch, String commit) throws Exception {
    return lines(repo, "rev-list", branch).contains(commit);
}

String id(Path repo, String name) throws Exception {
    return git(repo, "rev-parse", name).strip();
}

List<String> lines(Path repo, String... args) throws Exception {
    return git(repo, args).lines().toList();
}

String git(Path folder, String... args) throws Exception {
    List<String> command = new ArrayList<>(List.of("git"));
    command.addAll(List.of(args));
    Process process = new ProcessBuilder(command).directory(folder.toFile()).redirectErrorStream(true).start();
    String output = new String(process.getInputStream().readAllBytes());
    if (process.waitFor() != 0) {
        throw new IllegalStateException("git " + String.join(" ", args) + "\n" + output);
    }
    return output;
}
