package patterns.visitor;

class EvaluationVisitor implements Visitor<Integer> {
    public Integer visit(NumberNode n) {
        return n.value();
    }

    public Integer visit(AddNode n) {
        return n.left().accept(this) + n.right().accept(this);
    }
}
