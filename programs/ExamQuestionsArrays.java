public class ExamQuestionsArrays{
    public static void main(String[] args){
        for(int i=0;i<=args.length;i++){
            System.out.println(args[i]);
        }
    }
}
/* 
args value -> a b c
===============================
java ExamQuestionsArrays a b c     
a
b
c
Exception in thread "main" java.lang.ArrayIndexOutOfBoundsException: Index 3 out of bounds for length 3
        at ExamQuestionsArrays.main(ExamQuestionsArrays.java:4)

args value -> a b
===============================
java ExamQuestionsArrays a b  
a
b
Exception in thread "main" java.lang.ArrayIndexOutOfBoundsException: Index 2 out of bounds for length 2
        at ExamQuestionsArrays.main(ExamQuestionsArrays.java:4)


args value -> no value
===============================
java ExamQuestionsArrays    
Exception in thread "main" java.lang.ArrayIndexOutOfBoundsException: Index 0 out of bounds for length 0
        at ExamQuestionsArrays.main(ExamQuestionsArrays.java:4)

 */