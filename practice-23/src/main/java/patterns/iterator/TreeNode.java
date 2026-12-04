package patterns.iterator;

import java.util.*;

record TreeNode(String name, List<TreeNode> children) {

    TreeNode(String name, TreeNode... children) {
        this(name, List.of(children));
    }

    Iterable<TreeNode> depthFirst() {
        return () -> new DepthFirstIterator(this);
    }
}

