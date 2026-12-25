#define MAX 10000
char stack[MAX];
int top = -1;

void push(char c){
    stack[++top] = c;
}

char pop(){
    return stack[top--];
}

bool isValid(char* s) {
    top = -1;
    for(int i = 0;s[i] != '\0';i++){
        if(s[i] == '(' || s[i] == '[' || s[i] == '{') push(s[i]);

        else{
            if(top == -1) return false;

            else if((s[i] == ')' && pop() != '(') || (s[i] == ']' && pop() != '[') || (s[i] == '}' && pop() != '{')){
                return false;
            }
        }
    }
    return top == -1;
}
