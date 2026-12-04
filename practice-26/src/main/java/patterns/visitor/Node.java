package patterns.visitor;

interface Node {
    <R> R accept(Visitor<R> visitor);
}