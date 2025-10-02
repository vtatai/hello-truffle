package net.vitasystems.truffle.hellolang;

import com.oracle.truffle.api.frame.VirtualFrame;
import com.oracle.truffle.api.interop.TruffleObject;

public class HelloPrintNode extends HelloNode {

    private final String message;
    private final HelloLanguage.Context context;

    public HelloPrintNode(String message, HelloLanguage.Context context) {
        this.message = message;
        this.context = context;
    }

    @Override
    public Object execute(VirtualFrame frame) {
        context.println(message);
        return new TruffleObject() {};
    }
}
