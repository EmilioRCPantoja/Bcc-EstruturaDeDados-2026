#pragma once
#include<vector>

using namespace std;

void trocar(vector<int>& A, int a, int b){
    int t = 0;
    t = A[a];
    A[a] = A[b];
    A[b] = t;
}

void BubbleSort(vector<int>& A, int tam){

    for(int i = tam-1; i > 0; i--){
        
        for(int j = 0; j < i; j++){
            
            if(A[j] > A[j+1]){

                trocar(A,j,j+1);
            
            }
        }
    }

};
