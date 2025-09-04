package fileSystem;

import java.util.HashMap;
import java.util.Map;

/**
 * 文件系统节点类，表示文件或目录
 */
public class FileNode {
    private String name;
    private boolean isDirectory;
    private String content; // 仅对文件有效
    private FileNode parent;
    private Map<String, FileNode> children; // 仅对目录有效
    
    /**
     * 构造函数，创建一个目录节点
     */
    public FileNode(String name, FileNode parent) {
        this.name = name;
        this.parent = parent;
        this.isDirectory = true;
        this.children = new HashMap<>();
    }
    
    /**
     * 构造函数，创建一个文件节点
     */
    public FileNode(String name, String content, FileNode parent) {
        this.name = name;
        this.content = content;
        this.parent = parent;
        this.isDirectory = false;
    }
    
    // Getter和Setter方法
    public String getName() {
        return name;
    }
    
    public boolean isDirectory() {
        return isDirectory;
    }
    
    public String getContent() {
        return content;
    }
    
    public void setContent(String content) {
        if (!isDirectory) {
            this.content = content;
        }
    }
    
    public FileNode getParent() {
        return parent;
    }
    
    public Map<String, FileNode> getChildren() {
        return children;
    }
    
    /**
     * 添加子节点
     */
    public void addChild(FileNode child) {
        if (isDirectory) {
            children.put(child.getName(), child);
        }
    }
    
    /**
     * 移除子节点
     */
    public void removeChild(String name) {
        if (isDirectory) {
            children.remove(name);
        }
    }
    
    /**
     * 获取指定名称的子节点
     */
    public FileNode getChild(String name) {
        if (isDirectory) {
            return children.get(name);
        }
        return null;
    }
}