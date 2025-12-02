import java.util.HashMap;
import java.util.HashSet;
import java.util.Stack;
import java.util.stream.Collectors;

public class valid_parenthesis {

    public static void main(String[] args){

      /* String s1="{()[]}";
        int count=0;

        HashMap<Character,Integer> map1= new  HashMap<>();
        for(int i=0;i<s1.length();i++){
            char x=s1.charAt(i);

            if( x =='{' || x =='}' || x == '(' ||  x ==')' || x =='[' || x ==']'){
                count++;
                map1.put(x,map1.getOrDefault(x,0)+1);
            }
            if(count==0){
                break;
            }
        }

       Long result= map1.entrySet().stream().filter(x->x.getValue()==1).count();

        if(count==result){
            System.out.println("valid Parenthesis");
        }
        else{
            System.out.println("Invalid Parenthesis");
        }*/

        Stack<Character> stack = new Stack<>();

        /*for (char c : s1.toCharArray()) {
            if (c == '(' || c == '{' || c == '[') {
                stack.push(c);
            } else if (c == ')' || c == '}' || c == ']') {
                if (stack.isEmpty()) break;

                char top = stack.pop();
                if ((c == ')' && top != '(') ||
                        (c == '}' && top != '{') ||
                        (c == ']' && top != '[')) {
                    break;
                }
            }
        }*/






    }


}
