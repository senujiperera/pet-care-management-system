package PetClass3;

class TreeNode{
    int petId;
    String petName;
    TreeNode left, right;
    public TreeNode(int petId, String petName){
        this.petId = petId;
        this.petName = petName;
        left = right = null;
    }
}

public class BinarySearchTree{
    private TreeNode root;

    public void insert(int petId, String petName){
        root = insertRec(root, petId, petName);
    }

    private TreeNode insertRec(TreeNode root, int petId, String petName){
        if (root == null){
            root=new TreeNode(petId, petName);
            return root;
        }
        if (petId < root.petId){
            root.left = insertRec(root.left, petId, petName);
        } else if (petId > root.petId){
            root.right = insertRec(root.right, petId, petName);
        }
        return root;
    }

    public void inorder(){
        System.out.println("--- BST Inorder Traversal (Pets sorted by ID) ---");
        inorderRec(root);
        System.out.println();
    }

    private void inorderRec(TreeNode root){
        if (root != null){
            inorderRec(root.left);
            System.out.println("Pet ID: " + root.petId + ", Name: " + root.petName);
            inorderRec(root.right);
        }
    }
}