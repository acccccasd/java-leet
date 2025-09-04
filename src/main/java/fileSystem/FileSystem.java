package fileSystem;

import java.util.ArrayList;
import java.util.List;

/**
 * 文件系统管理类
 */
public class FileSystem {
    private FileNode root;
    private FileNode currentDirectory;
    
    /**
     * 构造函数，初始化文件系统
     */
    public FileSystem() {
        // 创建根目录
        root = new FileNode("root", null);
        root.addChild(new FileNode("home", root));
        root.getChild("home").addChild(new FileNode("user", root.getChild("home")));
        currentDirectory = root.getChild("home").getChild("user");
    }
    
    /**
     * 获取当前目录
     */
    public FileNode getCurrentDirectory() {
        return currentDirectory;
    }
    
    /**
     * 切换目录
     */
    public boolean changeDirectory(String path) {
        FileNode target = findNode(path);
        if (target != null && target.isDirectory()) {
            currentDirectory = target;
            return true;
        }
        return false;
    }
    
    /**
     * 创建目录
     */
    public boolean makeDirectory(String name) {
        if (currentDirectory.getChild(name) != null) {
            // 目录已存在
            return false;
        }
        FileNode newDir = new FileNode(name, currentDirectory);
        currentDirectory.addChild(newDir);
        return true;
    }
    
    /**
     * 创建文件
     */
    public boolean createFile(String name, String content) {
        if (currentDirectory.getChild(name) != null) {
            // 文件已存在
            return false;
        }
        FileNode newFile = new FileNode(name, content, currentDirectory);
        currentDirectory.addChild(newFile);
        return true;
    }
    
    /**
     * 删除节点
     */
    public boolean deleteNode(String name) {
        FileNode node = currentDirectory.getChild(name);
        if (node != null) {
            // 如果要删除的是当前目录，切换到父目录
            if (node == currentDirectory) {
                currentDirectory = currentDirectory.getParent() != null ? 
                    currentDirectory.getParent() : root;
            }
            currentDirectory.removeChild(name);
            return true;
        }
        return false;
    }
    
    /**
     * 读取文件内容
     */
    public String readFile(String name) {
        FileNode file = currentDirectory.getChild(name);
        if (file != null && !file.isDirectory()) {
            return file.getContent();
        }
        return null;
    }
    
    /**
     * 写入文件内容
     */
    public boolean writeFile(String name, String content) {
        FileNode file = currentDirectory.getChild(name);
        if (file != null && !file.isDirectory()) {
            file.setContent(content);
            return true;
        }
        return false;
    }
    
    /**
     * 列出当前目录内容
     */
    public List<String> listDirectory() {
        List<String> result = new ArrayList<>();
        if (currentDirectory.getChildren() != null) {
            for (String name : currentDirectory.getChildren().keySet()) {
                FileNode node = currentDirectory.getChild(name);
                if (node.isDirectory()) {
                    result.add(name + "/");
                } else {
                    result.add(name);
                }
            }
        }
        return result;
    }
    
    /**
     * 查找节点
     */
    public FileNode findNode(String path) {
        if (path.startsWith("/")) {
            // 绝对路径
            return findNodeByAbsolutePath(root, path.substring(1));
        } else {
            // 相对路径
            return findNodeByRelativePath(currentDirectory, path);
        }
    }
    
    /**
     * 根据绝对路径查找节点
     */
    private FileNode findNodeByAbsolutePath(FileNode startNode, String path) {
        if (path.isEmpty() || path.equals("")) {
            return startNode;
        }
        
        String[] parts = path.split("/", 2);
        String firstPart = parts[0];
        String remainingPath = parts.length > 1 ? parts[1] : "";
        
        FileNode child = startNode.getChild(firstPart);
        if (child == null) {
            return null;
        }
        
        if (remainingPath.isEmpty()) {
            return child;
        } else {
            return findNodeByAbsolutePath(child, remainingPath);
        }
    }
    
    /**
     * 根据相对路径查找节点
     */
    private FileNode findNodeByRelativePath(FileNode startNode, String path) {
        return findNodeByAbsolutePath(startNode, path);
    }
}