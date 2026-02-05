/*
 * +++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
 * + Copyright 2024. NHN Academy Corp. All rights reserved.
 * + * While every precaution has been taken in the preparation of this resource,  assumes no
 * + responsibility for errors or omissions, or for damages resulting from the use of the information
 * + contained herein
 * + No part of this resource may be reproduced, stored in a retrieval system, or transmitted, in any
 * + form or by any means, electronic, mechanical, photocopying, recording, or otherwise, without the
 * + prior written permission.
 * +++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
 */

package com.nhnacademy.customer.cart;

import com.nhnacademy.customer.exception.ProductAlreadyExistsException;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class Cart implements Serializable {

    private final List<CartItem> cartItems;

    public Cart() {
        // TODO#2-1 장바구니 아이템을 담을 수 있는 cartItems를 초기화합니다. 장바구니에 아이템이 추가될 때 동기화 처리를 위해 Collections.synchronizedList를 이용해 cartItems를 초기화합니다.
        // 즉 한 번에 한 아이템만 추가될 수 있고, 중복해서 추가될 수 없습니다.
        // https://docs.oracle.com/javase/6/docs/api/java/util/Collections.html#synchronizedList(java.util.List)
        cartItems = Collections.synchronizedList(new ArrayList<>());
        // 클래스 CarItem의 리스트인 cartItems은 새로운 빈 ArrayList를 만들어(빈 장바구니)
        // 한번에 한개를 넣을 수 있게 만드는 규칙을 가지게 synchronized라는 규칙의 리스트로 감싸준다
    }

    public void tryAddItem(CartItem cartItem) throws ProductAlreadyExistsException {
        // TODO#2-2 장바구니에 *똑같은*아이템이 이미 존재한다면 ProductAlreadyExistsException 예외가 발생합니다.
        synchronized(cartItems) {
            Iterator<CartItem> i = cartItems.iterator();

            while (i.hasNext()) {
                CartItem existItem = i.next();

                if (cartItem.equals(existItem)) {
                    throw new ProductAlreadyExistsException(cartItem.getProductId());
                }
            }
            // TODO#2-3 cartItem에 아이템을 추가하는 코드를 작성하세요.
            cartItems.add(cartItem);
        }
    }

    public void clear(){
        // TODO#2-4 장바구니 cartItems를 초기화합니다.
        cartItems.clear();
    }

    public List<CartItem> getCartItems() {
        // TODO#2-5 장바구니 아이템을 반환합니다.
        return this.cartItems;
    }

}
