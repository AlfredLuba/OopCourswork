/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.dowhile;

/**
 *
 * @author Alfred
 */
public class DoWhile {

    public static void main(String[] args) {
        int x =0;
        do{
            if(x%2==0){
                System.out.println(x);
            }
            x++;
        }
        while(x<25);
    }
}
