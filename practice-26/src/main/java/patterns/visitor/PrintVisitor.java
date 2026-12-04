package patterns.visitor;

class PrintVisitor implements Visitor<String> {
    public String visit(NumberNode n) {
        return String.valueOf(n.value());
    }

    public String visit(AddNode n) {
        return "(" + n.left().accept(this) + " + " + n.right().accept(this) + ")";
    }
}
