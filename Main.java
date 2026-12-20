// Thanakon Konkham 680610756
public class Main {
    public static void main(String[] args){
        // Create and test student records
        System.out.println(HealthRecord.getTallestHeight());
        System.out.println(HealthRecord.getShortestHeight());
        System.out.println(HealthRecord.getAverageHeight());
        //คนแรก แล้วก็เช็คส่วนสูง
        HealthRecord student1 = new HealthRecord(120);
        System.out.println(HealthRecord.getTallestHeight());
        System.out.println(HealthRecord.getShortestHeight());
        System.out.println(HealthRecord.getAverageHeight());
        //ทำเหมือนเดิม
        HealthRecord student2 = new HealthRecord(55);
        System.out.println(HealthRecord.getTallestHeight());
        System.out.println(HealthRecord.getShortestHeight());
        System.out.println(HealthRecord.getAverageHeight());

        HealthRecord student3 = new HealthRecord(280);
        System.out.println(HealthRecord.getAverageHeight());
        //ลองใส่ส่วนสูงเกินเกณ
        // Display individual records
        System.out.println(student1.getDetails()); // Expected: 120
        System.out.println(student2.getDetails()); // Expected: 55
        System.out.println(student3.getDetails()); // Expected: 165 (default, as 280 is invalid)

        // Display class statistics
        System.out.println(HealthRecord.getClassDetails()); // Expected: tallest=120, shortest=55
    }
}
