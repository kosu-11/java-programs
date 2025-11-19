 class ESC {
    private int age;
    private String name;
    public int getage(int b){
        return age;
    }
    public String getname(){
        return name;
    }
    public void setage(int a){
        this.age = a;
    }

}
 public class Class{
    public static void main(String args[]){
        ESC obj = new ESC();
        obj.setage(4);
        obj.getage(12);
        System.out.println(obj);
    }
}
