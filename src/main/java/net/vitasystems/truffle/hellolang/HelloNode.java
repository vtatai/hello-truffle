package net.vitasystems.truffle.hellolang;

import com.oracle.truffle.api.frame.VirtualFrame;
import com.oracle.truffle.api.nodes.Node;

public abstract class HelloNode extends Node {
    public abstract Object execute(VirtualFrame frame);
}
