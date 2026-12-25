int lengthOfLastWord(char* s) {
    char *token = strtok(s," ");
    char c[10000];
    while(token != NULL){
        strcpy(c,token);
        token = strtok(NULL," ");
    }
    return strlen(c);
}
