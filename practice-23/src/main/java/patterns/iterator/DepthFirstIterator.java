package patterns.iterator;

import java.util.*;

class DepthFirstIterator implements Iterator<TreeNode> {
    private final Deque<TreeNode> stack = new ArrayDeque<>();

    DepthFirstIterator(TreeNode root) {
        if (root != null) stack.push(root);
    }

    @Override
    public boolean hasNext() {
        return !stack.isEmpty();
    }

    @Override
    public TreeNode next() {
        if (stack.isEmpty()) throw new NoSuchElementException();
        TreeNode node = stack.pop();
        List<TreeNode> kids = node.children();
        for (int i = kids.size() - 1; i >= 0; i--) { // зворотний порядок -> найлівіший нащадок відвідується першим
            stack.push(kids.get(i));
        }
        return node;
    }
}
