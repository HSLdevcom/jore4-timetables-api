package fi.hsl.jore4.timetables.service

import java.util.UUID

class StagingVehicleScheduleFrameNotOwnedException(
    message: String,
    val stagingVehicleScheduleFrameId: UUID
) : RuntimeException(message)
