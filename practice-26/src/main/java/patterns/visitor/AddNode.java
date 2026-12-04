package patterns.visitor;

record AddNode(Node left, Node right) implements Node {
    public <R> R accept(Visitor<R> visitor) {
        return visitor.visit(this);
    } // this is an AddNode
}
