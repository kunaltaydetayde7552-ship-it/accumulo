/*
 * Licensed to the Apache Software Foundation (ASF) under one
 * or more contributor license agreements.  See the NOTICE file
 * distributed with this work for additional information
 * regarding copyright ownership.  The ASF licenses this file
 * to you under the Apache License, Version 2.0 (the
 * "License"); you may not use this file except in compliance
 * with the License.  You may obtain a copy of the License at
 *
 *   https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing,
 * software distributed under the License is distributed on an
 * "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY
 * KIND, either express or implied.  See the License for the
 * specific language governing permissions and limitations
 * under the License.
 */
package org.apache.accumulo.manager.compaction.coordinator;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.file.Path;
import java.util.concurrent.atomic.AtomicBoolean;

import org.apache.accumulo.core.metadata.schema.Ample;
import org.junit.jupiter.api.Test;

/** Regression coverage for issue #6711: rejected reservations must not create tablet directories. */
public class CompactionCoordinatorDirectoryTest {

  @Test
  public void rejectedReservationDoesNotCreateTabletDirectory() {
    AtomicBoolean created = new AtomicBoolean();
    Path tabletDir = Path.of("/accumulo/tables/1/t-0001");

    CompactionCoordinator.createTabletDirIfAccepted(Ample.ConditionalResult.Status.REJECTED,
        ignored -> created.set(true), tabletDir);
    assertFalse(created.get());

    CompactionCoordinator.createTabletDirIfAccepted(Ample.ConditionalResult.Status.ACCEPTED,
        ignored -> created.set(true), tabletDir);
    assertTrue(created.get());
  }
}
