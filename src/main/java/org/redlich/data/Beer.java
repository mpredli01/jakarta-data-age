/*
 * Copyright (c), Eclipse Foundation, Inc. and its licensors.
 *
 * All rights reserved.
 *
 * This program and the accompanying materials are made available under the
 * terms of the Eclipse Distribution License v1.0, which is available at
 * https://www.eclipse.org/org/documents/edl-v10.php
 *
 * SPDX-License-Identifier: BSD-3-Clause
 */
package org.redlich.data;

import jakarta.nosql.Column;
import jakarta.nosql.Entity;
import jakarta.nosql.Id;

import java.util.Objects;

@Entity
public class Beer {

    @Id
    private int id;

    @Column
    private String name;

    @Column
    private String brewer;

    @Column
    private String type;

    @Column
    private double abv;

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setBrewer(String brewer) {
        this.brewer = brewer;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setAbv(double abv) {
        this.abv = abv;
    }

    public Beer() {
        id = 0;
        name = "{ beer name }";
        brewer = "{ brewer name }";
        type = "Ale";
        abv = 10.0;
        }

    private Beer(int id, String name, String brewer, String type, double abv) {
        this.id = id;
        this.name = name;
        this.brewer = brewer;
        this.type = type;
        this.abv = abv;
        }

    public int getId() {
        return id;
        }

    public String getName() {
        return name;
        }

    public String getBrewer() {
        return brewer;
        }

    public String getType() {
       return type;
    }

    public double getAbv() {
        return abv;
        }

    @Override
    public String toString() {
        return "Beer { " +
                "id = '" + getId() + '\'' +
                ", name = '" + getName() + '\'' +
                ", brewer = '" + getBrewer() + '\'' +
                ", type = '" + getType() + '\'' +
                ", abv = '" + getAbv() + '\'' +
                " }\n";
        }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Beer beer = (Beer) o;
        return id == beer.id
                && Objects.equals(name, beer.name)
                && Objects.equals(brewer, beer.brewer)
                && Objects.equals(type, beer.type)
                && Double.compare(abv, beer.abv) == 0;
        }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, brewer, type, abv);
        }
    }
