package fi.hsl.jore4.timetables.service

import fi.hsl.jore.jore4.jooq.vehicle_schedule.tables.pojos.VehicleScheduleFrame
import fi.hsl.jore4.timetables.enumerated.TimetablesPriority
import java.util.UUID

private const val TEST_USER_ID = "test-user"

fun CombineTimetablesService.combineTimetables(
    stagingVehicleScheduleFrameIds: List<UUID>,
    targetPriority: TimetablesPriority
): List<UUID> = combineTimetables(stagingVehicleScheduleFrameIds, targetPriority, TEST_USER_ID)

fun ReplaceTimetablesService.replaceTimetables(
    stagingVehicleScheduleFrameIds: List<UUID>,
    targetPriority: TimetablesPriority
): List<UUID> = replaceTimetables(stagingVehicleScheduleFrameIds, targetPriority, TEST_USER_ID)

fun ReplaceTimetablesService.fetchVehicleScheduleFramesToReplace(
    stagingVehicleScheduleFrameId: UUID,
    targetPriority: TimetablesPriority
): List<VehicleScheduleFrame> = fetchVehicleScheduleFramesToReplace(stagingVehicleScheduleFrameId, targetPriority, TEST_USER_ID)
