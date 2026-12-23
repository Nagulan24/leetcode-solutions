class Solution {
    public int compress(char[] chars) {
    int write =0;
    int read =0;

    while(read<chars.length){
        int count=0;
        char ch = chars[read];

        while(read<chars.length &&ch==chars[read]){
            count++;
            read++;
        }

        chars[write]= ch;
        write++;

        if(count>=2){

        String s = Integer.toString(count);

        for(int k=0;k<s.length();k++){
            chars[write++] = s.charAt(k);
        }
        }
    }
    return write;
    }
}