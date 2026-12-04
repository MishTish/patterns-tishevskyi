package patterns.visitor;

record NumberNode(int value) implements Node {
    public <R> R accept(Visitor<R> visitor) {
        return visitor.visit(this);
    } // this is a NumberNode
}
