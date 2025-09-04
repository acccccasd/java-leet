package com.gxj.leetcode.ali;

/**
 * @author: gxj
 * @create: 2025-08-21 20:05
 **/
public class Demo2 {
    public static void main(String[] args) {
//        "1_0_0" > "0_9_5", 返回1

//        "2_0" < "2_0_5", 返回-1

//        "3" = "3_0", 返回0


//        System.out.println(compareVersion("1_0_0", "0_9_5"));
        System.out.println(compareVersion("2_0", "2_0_5"));
        System.out.println(compareVersion("3", "3_0"));
    }

    static class Version {
        int major;
        int minor;
        int patch;

        Version(String version) {
            String[] split = version.split("_");
            if (split.length == 1) {
                major = Integer.parseInt(split[0]);
            }
            if (split.length == 2) {
                major = Integer.parseInt(split[0]);
                minor = Integer.parseInt(split[1]);
            }
            if (split.length == 3) {
                major = Integer.parseInt(split[0]);
                minor = Integer.parseInt(split[1]);
                patch = Integer.parseInt(split[2]);
            }
        }
    }

    static int compareVersion(String version1, String version2) {
        Version v1 = new Version(version1);
        Version v2 = new Version(version2);
        if (v1.major > v2.major) {
            return 1;
        } else if (v1.major < v2.major) {
            return -1;
        } else {
            if (v1.minor > v2.minor) {
                return 1;
            } else if (v1.minor < v2.minor) {
                return -1;
            } else {
                if (v1.patch > v2.patch) {
                    return 1;
                }else if(v1.patch < v2.patch){
                    return -1;
                }
            }
        }
        return 0;
    }
}
