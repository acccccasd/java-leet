package fileSystem;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * 文件系统演示类
 */
public class FileSystemDemo {
    public static void main(String[] args) {
        // 创建文件系统
        FileSystem fs = new FileSystem();
        
        System.out.println("=== 内存文件管理系统演示 ===");
        
        // 显示当前目录
        System.out.println("当前目录: " + getNodePath(fs.getCurrentDirectory()));
        
        // 列出当前目录内容
        System.out.println("当前目录内容: " + fs.listDirectory());
        
        // 创建目录
        System.out.println("\n创建目录 'documents' 和 'pictures'");
        fs.makeDirectory("documents");
        fs.makeDirectory("pictures");
        
        // 列出当前目录内容
        System.out.println("当前目录内容: " + fs.listDirectory());
        
        // 创建文件
        System.out.println("\n在当前目录创建文件 'readme.txt'");
        fs.createFile("readme.txt", "这是一个示例文件。\n欢迎使用内存文件管理系统！");
        
        // 列出当前目录内容
        System.out.println("当前目录内容: " + fs.listDirectory());
        
        // 读取文件内容
        System.out.println("\n读取 'readme.txt' 的内容:");
        System.out.println(fs.readFile("readme.txt"));
        
        // 切换到documents目录
        System.out.println("\n切换到 'documents' 目录");
        fs.changeDirectory("documents");
        System.out.println("当前目录: " + getNodePath(fs.getCurrentDirectory()));
        
        // 在documents目录中创建文件
        System.out.println("\n在 'documents' 目录中创建文件 'note1.txt' 和 'note2.txt'");
        fs.createFile("note1.txt", "这是第一个笔记文件。\n记录一些重要信息。");
        fs.createFile("note2.txt", "这是第二个笔记文件。\n记录更多重要信息。");
        
        // 列出documents目录内容
        System.out.println("'documents' 目录内容: " + fs.listDirectory());
        
        // 读取note1.txt的内容
        System.out.println("\n读取 'note1.txt' 的内容:");
        System.out.println(fs.readFile("note1.txt"));
        
        // 返回上级目录
        System.out.println("\n返回上级目录");
        fs.changeDirectory("..");
        System.out.println("当前目录: " + getNodePath(fs.getCurrentDirectory()));
        
        // 列出当前目录内容
        System.out.println("当前目录内容: " + fs.listDirectory());
        
        // 删除文件
        System.out.println("\n删除文件 'readme.txt'");
        fs.deleteNode("readme.txt");
        
        // 列出当前目录内容
        System.out.println("当前目录内容: " + fs.listDirectory());
        
        // 展示绝对路径查找功能
        System.out.println("\n查找 '/home/user/documents/note1.txt':");
        FileNode file = fs.findNode("/home/user/documents/note1.txt");
        if (file != null) {
            System.out.println("找到文件: " + getNodePath(file));
            System.out.println("文件内容: " + file.getContent());
        } else {
            System.out.println("未找到文件");
        }
        
        System.out.println("\n=== 演示结束 ===");
    }
    
    /**
     * 获取节点的路径
     */
    private static String getNodePath(FileNode node) {
        if (node == null) return "";
        
        StringBuilder path = new StringBuilder();
        Deque<String> pathParts = new ArrayDeque<>();
        
        FileNode current = node;
        while (current != null) {
            pathParts.addFirst(current.getName());
            current = current.getParent();
        }
        
        for (String part : pathParts) {
            path.append("/").append(part);
        }
        
        return path.toString();
    }
}