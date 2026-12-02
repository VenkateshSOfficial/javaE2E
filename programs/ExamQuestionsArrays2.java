public class ExamQuestionsArrays2{
    public static void main(String[] args){
        String[] argh={"x","y","z"};
        args=argh;
        for(String s:argh){
            System.out.println(s);
        }

    }
}

/* 

java ExamQuestionsArrays2 A B C
x
y
z

java ExamQuestionsArrays2 A B  
x
y
z

java ExamQuestionsArrays2    
x
y
z

*/