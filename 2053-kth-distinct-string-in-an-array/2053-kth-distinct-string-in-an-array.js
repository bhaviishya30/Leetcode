/**
 * @param {string[]} arr
 * @param {number} k
 * @return {string}
 */
var kthDistinct = function(arr, k) {
    let s="";
    let c2=0;
    for(let i=0;i<arr.length;i++){
        let c=0;
        for(let j=0;j<arr.length;j++){
            if(arr[i]==arr[j]){
                c++;
            }
        }
        
        if(c==1){
            c2++;
            if(c2==k){
                 s = arr[i];
                return s;
            }
        }
    }
    return s;
    
};