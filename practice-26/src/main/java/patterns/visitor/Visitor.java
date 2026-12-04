package patterns.visitor;

interface Visitor<R> {
    R visit(NumberNode node);

    R visit(AddNode node);
}
