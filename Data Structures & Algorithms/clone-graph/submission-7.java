/*
Definition for a Node.
class Node {
    public int _val;
    public List<Node> neighbors;
    public Node() {
        _val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        _val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        _val = _val;
        neighbors = _neighbors;
    }
}
*/

class Solution {
    public Node cloneGraph(Node node) {
        if(node == null) return null;

        Node[] nodes = new Node[101];
        Arrays.fill(nodes, null);

        Node copy = new Node(node.val);
        dfs(node, copy, nodes);

        return copy;
    }

    private void dfs(Node node, Node copy, Node[] nodes){
        nodes[copy.val] = copy;

        for(Node n : node.neighbors){
            if(nodes[n.val] == null){
                Node newNode = new Node(n.val);
                copy.neighbors.add(newNode);
                dfs(n, newNode, nodes);
            }
            else{
                copy.neighbors.add(nodes[n.val]);
            }
        }
    }
}