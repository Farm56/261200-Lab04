// Pongsapak Apichai 680610772
public class HealthRecord {
    private int height;
    private static final int MIN_PERMITTED_HEIGHT = 30;
    private static final int MAX_PERMITTED_HEIGHT = 275;
    private static final int DEFAULT_HEIGHT = 165;
    //เฉพาะคนแรก
    private static int tallestHeight = MIN_PERMITTED_HEIGHT;
    private static int shortestHeight = MAX_PERMITTED_HEIGHT;
    private static int counter = 0; //นับจำนวนนักเรียน
    private static double averageHeight; //สูงเฉลี่ย
    public HealthRecord(int height) { //เช็คที่เดียวตอนสร้าง
        this.setHeight(height);
        counter++; // บวกนักเรียนเพิ่มคนนึง ตอนสร้างคนใหม่เสร็จ
    }

    public int getHeight() {
        return height;
    }
    //เช็คส่วนสูงแล้วก็อัพเดท
    public void setHeight(int height) {
        if(MIN_PERMITTED_HEIGHT<= height && height <= MAX_PERMITTED_HEIGHT)
            this.height = height;
        else
            this.height = DEFAULT_HEIGHT;

        if (this.height > tallestHeight){
            tallestHeight = this.height;
        }
        if (this.height < shortestHeight){
            shortestHeight = this.height;
        }

        // คิดค่าเฉลี่ยส่วนสูงใหม่ โดยเอา this.height ที่เช็คเกณฑ์แล้วมาคำนวณ
        if (counter == 0) {
            averageHeight = this.height; // ถ้าเพิ่งมีคนแรก ค่าเฉลี่ยก็คือส่วนสูงคนนี้เลย
        } else {
            averageHeight = (averageHeight * counter + this.height) / (counter + 1.0); // คนต่อๆ ไปก็เข้าสูตรแล้วหารแบบทศนิยม
        }
    }
    //คนที่สูงที่สุด
    public static int getTallestHeight(){
        return tallestHeight;
    }
    //คนที่เตี้ยที่สุด
    public static int getShortestHeight() {
        return shortestHeight;
    }

    // เอาไว้ดึงค่าเฉลี่ยส่วนสูงของทั้งห้องไปใช้
    public static double getAverageHeight() {
        return averageHeight;
    }

    public String getDetails() {
        return "Height (cm): " + getHeight();
    }
    //บอกส่วนสูงคนที่เตี้ยกับคนที่สูงสุด
    public static String getClassDetails() {
        return "The tallest height (cm): " + getTallestHeight() + "\n" +
                "The shortest height (cm): " + getShortestHeight() + "\n" +
                //ค่าเฉลี่ยส่วนสูง
                String.format("The average height (cm): %.2f", getAverageHeight());
    }
}
