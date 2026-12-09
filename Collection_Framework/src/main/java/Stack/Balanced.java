package Stack;

import java.util.*;
public class Balanced {
    void main(){

                Stack<Character> s = new Stack<>();

                String str ="(a+b*{c-d}";

                for (int i = 0; i < str.length(); i++) {
                    char ch = str.charAt(i);

                    if (ch == '(' || ch == '{' || ch == '[') {
                        s.push(ch);
                    }
                    else if (ch == ')' || ch == '}' || ch == ']') {
                        if (s.isEmpty()) {
                            System.out.println("Not Balanced");
                            return;
                        }

                        char top = s.pop();

                        if ((ch == ')' && top != '(') ||
                                (ch == '}' && top != '{') ||
                                (ch == ']' && top != '[')) {
                            System.out.println("Not Balanced");
                            return;
                        }
                    }
                }

                if (s.isEmpty())
                    System.out.println("Balanced");
                else
                    System.out.println("Not Balanced");
            }
        }
