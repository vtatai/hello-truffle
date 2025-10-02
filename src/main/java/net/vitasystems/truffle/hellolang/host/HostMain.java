package net.vitasystems.truffle.hellolang.host;

import org.graalvm.polyglot.Context;

public class HostMain {
    public static void main(String[] args) {
        try (Context ctx = Context.newBuilder("hello-lang")
                .allowAllAccess(true)
                .build()) {
            ctx.eval("hello-lang", "print \"Hello from embedded language!\"");
        }
    }
}
