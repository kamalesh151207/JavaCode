public class Buffer {
    public static void main(String[] args){
        StringBuffer sb=new StringBuffer();
        sb.append("Java");
        System.out.println(sb);
        sb.insert(1, "Aswanth");
        System.out.println(sb);
        System.out.println(sb.isEmpty());
        sb.delete(1,8);
        System.out.println(sb);
    }
}
