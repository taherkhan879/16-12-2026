class Main {
    public static void main(String[] args) {
        long startTime=System.currentTimeMillis();
        StringBuffer sb=new StringBuffer("hello");
          for(int i=0;i<1000;i++){
              sb.append("Taher");
          }
          System.out.println("time bu StringBuffer :"+(System.currentTimeMillis()+"ms"));
          startTime=System.currentTimeMillis();
            StringBuilder sb1=new StringBuilder("hello");
          for(int i=0;i<1000;i++){
              sb1.append("Taher");
          }
          System.out.println("time in StringBuilder :"+(System.currentTimeMillis()+"ms"));
          startTime=System.currentTimeMillis();
            String sb2=new String("hello");
          for(int i=0;i<1000;i++){
              sb2=sb2+"Taher";
          }
          System.out.println("time bu StringBuffer :"+(System.currentTimeMillis()+"ms"));
         
    }
}
