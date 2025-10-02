package net.vitasystems.truffle.hellolang;

import com.oracle.truffle.api.CallTarget;
import com.oracle.truffle.api.nodes.RootNode;

public class HelloParser {

    public static CallTarget parse(HelloLanguage language, HelloLanguage.Context context, String code) {
        HelloPrintNode body = new HelloPrintNode(code.replace("print ", "")
                .replace("\"", ""), context);

        RootNode root = new RootNode(language) {
            @Override
            public Object execute(com.oracle.truffle.api.frame.VirtualFrame frame) {
                return body.execute(frame);
            }
        };

        return root.getCallTarget();
    }
}
