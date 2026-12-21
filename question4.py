jersey=[3, 1, 3, 2, 1, 3, 4]
count={}
for i in jersey:
    if i in count:
        count[i]+=1
    else:
        count[i]=1
for i in count:
    print("jersey ",i,":",count[i])
