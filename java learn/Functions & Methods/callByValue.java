public class callByValue {
    public static void swapnumber(int a, int b){
        int temp = a;
        a = b;
        b = temp;
    
    }
    public static void main(String[] args) {
        int a  = 20;
        int b = 5;
        swapnumber(a, b);
        System.out.println("a = "+a);
        System.out.println("b = "+b);

        
    }
    
}

/*
Swap the numbers : java Always call by value
swap : value change 


note : Call by value ka concept => 
    agr aap java ke undr koyi value ko pass krte hai to vo original variables pass nhi hoti yani main ke undr ki value pass bhi hoti 
    original variable ki eek copy bnta hai aur vo copy aapke dusre function ke paas jata hai jaise mere paas jo ye function a hai ye jo a hai vo hmare main wale a ke 
    eek copy hain mtlb original a nhi hai , java ke undr jitne bhu function hai vo always call by value pr worrk krte hai .

    call by Referance : vo function jinke undr hm original valu ko hi pass krte hai vo function ki hm boolte hai call by Referance and haaa 
    call by Refrence wale jo function hai vo C++ ke undr dekhne ko milte hai  java ke undr bs call by value chlta hian function ke undr yani hr baar 
    variables ki copy jani hai function ke udrrrrrrrrr
                         
 */
