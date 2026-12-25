#define ALPHABET 26

struct Trie{
	struct Trie* children[ALPHABET];
	bool EOW;
};

struct Trie* CreateNode(){
	struct Trie* node = (struct Trie*)malloc(sizeof(struct Trie));

	for(int i = 0;i<ALPHABET;i++){
		node->children[i] = NULL;
	}

    node->EOW = false;
	return node;
}


void insert(struct Trie* root, const char* key){
	struct Trie* tmp = root;
	
	while(*key){
		int index = *key - 'a';
		
		if(!tmp->children[index]){
			tmp->children[index] = CreateNode();
		}

		tmp = tmp->children[index];
		key++;
	}
	
	tmp->EOW = true;
}

int count(struct Trie* root,int *index){
	int count = 0;
	
	for(int i = 0;i<26;i++){
		if(root->children[i]){
			count++;
			*index = i;
		}
	}
	return count;
}

void LCP(struct Trie *root, char *prefix) {
    struct Trie *curr = root;
    int index;
    int level = 0;

    while (count(curr, &index) == 1 && !curr->EOW) {
        prefix[level++] = index + 'a';
        curr = curr->children[index];
    }
    prefix[level] = '\0';
}

char* longestCommonPrefix(char** strs, int strsSize) {

    if(strsSize == 0) return "";
    struct Trie* root = CreateNode();

    for(int i = 0;i<strsSize;i++){
        insert(root,strs[i]);
    }

    char *prefix = (char*)malloc(201*sizeof(char));
    LCP(root,prefix);

    return prefix;
}
