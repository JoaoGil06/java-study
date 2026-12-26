// Creates the practice folder "git-equipa", next to the folder of the course:
//   server.git  the shared repository (plays the part of GitHub)
//   shop        your copy, where you work
// To start again from zero, delete "git-equipa" and run this file again.

Path root = Path.of("..", "..", "..", "git-equipa").toAbsolutePath().normalize();

void main() throws Exception {
    if (Files.exists(root)) {
        IO.println("Already there: " + root);
        IO.println("Delete that folder first, if you want to start again.");
        return;
    }
    Files.createDirectories(root);
    Path server = root.resolve("server.git");
    Path shop = root.resolve("shop");
    Path rita = root.resolve("rita");

    git(root, "init", "--bare", "-b", "main", "server.git");

    // Rita starts the project
    git(root, "clone", server.toString(), "rita");
    git(rita, "config", "user.name", "Rita");
    git(rita, "config", "user.email", "rita@shop.example");
    git(rita, "config", "commit.gpgsign", "false");
    git(rita, "switch", "-c", "main");
    write(rita, "OrderTotal.java", """
            public class OrderTotal {
                static int of(int unitPrice, int quantity) {
                    return unitPrice * quantity;
                }
            }
            """);
    commit(rita, "Add order total");
    write(rita, "Shipping.java", shipping(50));
    commit(rita, "Add shipping rules");
    git(rita, "push", "-u", "origin", "main");

    // your copy, with a branch that you never pushed
    git(root, "clone", server.toString(), "shop");
    git(shop, "config", "core.editor", "true");    // accept the default messages, no editor
    git(shop, "config", "commit.gpgsign", "false");
    git(shop, "switch", "-c", "feature/gift-wrap");
    write(shop, "GiftWrap.java", """
            public class GiftWrap {
                static final int COST = 2;
            }
            """);
    commit(shop, "Add gift wrap cost");
    write(shop, "GiftWrap.java", """
            public class GiftWrap {
                static final int COST = 2;
                static final int MAX_MESSAGE_LENGTH = 100;
            }
            """);
    commit(shop, "Limit gift message length");
    git(shop, "switch", "main");

    // meanwhile, Rita goes on working
    write(rita, "Shipping.java", shipping(40));
    commit(rita, "Lower free shipping to 40");
    git(rita, "push");

    IO.println("Ready. Work in: " + shop);
}

String shipping(int freeFrom) {
    return """
            /** Shipping, in whole euros. */
            public class Shipping {
                static final int FREE_FROM = %d;
                static final int COST = 4;

                static int costOf(int total) {
                    if (total >= FREE_FROM) {
                        return 0;
                    }
                    return COST;
                }
            }
            """.formatted(freeFrom);
}

void write(Path repo, String name, String text) throws Exception {
    Files.writeString(repo.resolve(name), text);
}

void commit(Path repo, String message) throws Exception {
    git(repo, "add", ".");
    git(repo, "commit", "-m", message);
}

void git(Path folder, String... args) throws Exception {
    List<String> command = new ArrayList<>(List.of("git"));
    command.addAll(List.of(args));
    Process process = new ProcessBuilder(command).directory(folder.toFile()).redirectErrorStream(true).start();
    String output = new String(process.getInputStream().readAllBytes());
    if (process.waitFor() != 0) {
        throw new IllegalStateException("git " + String.join(" ", args) + "\n" + output);
    }
}
