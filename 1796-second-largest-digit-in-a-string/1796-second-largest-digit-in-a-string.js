/**
 * @param {string} s
 * @return {number}
 */
var secondHighest = function(s) {
    var max = -1;
    var smax = -1;
    for(let i=0;i<s.length;i++){
        if(s[i]>=0 && s[i]<=9){
            if(s[i]>max){
                max=s[i];
            }
        }
    }
     for(let i=0;i<s.length;i++){
        if(s[i]>=0 && s[i]<=9){
            if(s[i]>smax && s[i]!=max){
                smax=s[i];
            }
        }
    }
    return Number(smax);
    
};