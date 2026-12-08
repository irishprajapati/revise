package claude.Day1.Exercise1;

public class TwoDimensionalArray {

    public static void main(String[] args) {

        // int[][] data = {
        //     {1, 2, 3, 4},
        //     {5, 6, 7, 8}
        // };
        // System.out.println(data[1][2]);
        // System.out.println(data[0][3]);
        //System.out.println(data[2][2]);
        //System.out.println(data[1].length);
        // String[][] studentsData = {
        //     {"erish", "suman", "bikash", "dikesh"},
        //     {"sumana", "swornil", "database"}
        // };
        // // System.out.println(studentsData[0][0]);
        // // System.out.println(studentsData.length);
        // // //System.out.println(studentsData[studentsData-1]);
        // // System.out.println(studentsData[0].length);
        // for (int i = 0; i < studentsData.length; i++) {
        //     for (int a = 0; a < studentsData[i].length; a++) {
        //         System.out.println(studentsData[i][a]);
        //     }
        // }
        int[][] nums = {
            {1, 2, 3, 4},
            {5, 6, 7, 8}
        };
        for (int i = 0; i < nums.length; i++) {
            for (int a = 0; a < nums[i].length; a++) {
                System.out.println(nums[i][a]);
            }
            // System.out.println();
        }
    }

}
