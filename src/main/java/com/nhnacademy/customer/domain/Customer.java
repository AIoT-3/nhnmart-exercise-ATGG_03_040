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

package com.nhnacademy.customer.domain;

import com.nhnacademy.customer.exception.InsufficientFundsException;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import java.util.Objects;

@Slf4j
public class Customer {

    private long id;
    private String name;

    private int money;

    public Customer(long id, String name, int money) {
        // TODO#1-1 id < 1 또는 name이 null이거나 ""인 경우, 또는 money < 0이면 IllegalArgumentException이 발생합니다.
        if ( id < 1 || name == null || name.isEmpty() || money < 0 ) {
            log.error("잘못된 고객 생성 정보: id={}, name={}, money={}", id, name, money);
            throw new IllegalArgumentException();
        }
        // TODO#1-2 id, name, money를 초기화합니다.
        this.id = id;
        this.name = name;
        this.money = money;
    }

    public long getId() {
        // TODO#1-3 메서드를 구현하세요. id를 반환합니다.
        return id;
    }

    public String getName() {
        // TODO#1-4 메서드를 구현하세요. name을 반환합니다.
        return name;
    }

    public int getMoney() {
        // TODO#1-5 메서드를 구현하세요. money를 반환합니다.
        return money;
    }

    public synchronized void pay(int amount) throws InsufficientFundsException {
        // TODO#1-6 amount(결제할 금액) < 0이면 IllegalArgumentException이 발생합니다.
        if ( amount < 0) {
            log.error("결제할 금액이 0보다 작을 수는 없습니다.");
            throw new IllegalArgumentException();
        }
        // TODO#1-7 money(회원 보유 금액) < amount(결제할 금액)이면 InsufficientFundsException이 발생합니다.
        if (money < amount) {
            log.error("잔액이 부족합니다 현재 잔액 : " + this.money);
            throw new InsufficientFundsException();
        }
        // TODO#1-8 메서드를 구현합니다. money에서 amount만큼 차감합니다.
        this.money = money - amount;
        log.debug("customer: {}, pay : {}", this, amount);
    }

    @Override
    public String toString() {
        // TODO#1-9 id, name, money가 반환될 수 있도록 구현합니다.
        return "id : " + id + ", 이름 : " + name + ", 보유금액 : " + money ;
    }

    // TODO#1-10 Customer 객체 비교를 위해 구현합니다. (비교 기준: id, name, money 일치)
    @Override
    public boolean equals(Object o) {
       if ( o instanceof Customer) {
           Customer other = (Customer) o;

           if (this.id == other.getId() && this.name.equals(other.getName()) && this.money == other.getMoney()) {
               return true;
           } else {
               return false;
           }

       }
       return false;
    }

    // TODO#1-11 (id, name, money) 기준으로 hashCode()를 구현합니다.
    @Override
    public int hashCode() {
        return Objects.hash(id, name, money);
        // Customer가 아니라 Objects인 이유는 고객의 데이터 그자체를 해시코드를 구현하게 되면 복잡한 계산이 되지만 O
        // bjects라는 도구의 기능들을 모아놓은 곳에서 hash를 계산할 수 있기 때문
    }
}
