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

import jakarta.data.page.Page;
import jakarta.data.page.PageRequest;
import jakarta.data.repository.Delete;
import jakarta.data.repository.Find;
import jakarta.data.repository.Insert;
import jakarta.data.repository.OrderBy;
import jakarta.data.repository.Repository;
import jakarta.ws.rs.Path;
import org.eclipse.jnosql.rest.RestDTO;
import org.eclipse.jnosql.rest.RestRepository;

import java.util.Optional;

@Repository
@RestRepository(path = "/beers")
@RestDTO
public interface BeerRepository {

    @Insert
    Beer insert(Beer beer);

    @Find
    Optional<Beer> findById(int id);

    @Delete
    void delete(int id);

    @Find
    @OrderBy("id")
    @Path("")
    Page<Beer> findAll(PageRequest request);
    }
