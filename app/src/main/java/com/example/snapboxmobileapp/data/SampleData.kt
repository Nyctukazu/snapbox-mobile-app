package com.example.snapboxmobileapp.data

import com.example.snapboxmobileapp.data.local.*

suspend fun populateSampleDataIfNeeded(db: AppDatabase) {
    val holderDao = db.holderDao()
    if (holderDao.getCount() > 0) return

    val categoryDao = db.categoryDao()
    val assetDao = db.assetDao()
    val assignmentDao = db.assignmentDao()

    val now = System.currentTimeMillis()
    val dayMs = 86_400_000L

    // 1. Categories
    val mediaId = categoryDao.upsert(CategoryEntity(name = "Media", description = "Media & Projection equipment"))
    val musicId = categoryDao.upsert(CategoryEntity(name = "Music", description = "Instruments & Audio gear"))
    val adminId = categoryDao.upsert(CategoryEntity(name = "Admin", description = "Office equipment"))

    // 2. Holders (matching the screenshot)
    val h1 = holderDao.upsert(HolderEntity(firstName = "Flora Mayumi", lastName = "Sakura", email = "floramsakura@gmail.com", ministry = "Media Ministry", contactNumber = "0917 123 4567"))
    val h2 = holderDao.upsert(HolderEntity(firstName = "Marco", lastName = "Dela Cruz", email = "marcodc@gmail.com", ministry = "Music Ministry", contactNumber = "0918 555 0142"))
    val h3 = holderDao.upsert(HolderEntity(firstName = "Paolo", lastName = "Santos", email = "paolosantos@gmail.com", ministry = "Ushering", contactNumber = "0905 441 7720"))
    val h4 = holderDao.upsert(HolderEntity(firstName = "Anna", lastName = "Reyes", email = "annareyes@gmail.com", ministry = "Youth Ministry", contactNumber = "0927 300 8891"))
    val h5 = holderDao.upsert(HolderEntity(firstName = "Grace", lastName = "Villanueva", email = "gvillanueva@gmail.com", ministry = "Admin Office", contactNumber = "0916 202 3345"))

    // 3. Assets for Flora (h1)
    val a1 = assetDao.upsert(AssetEntity(name = "Samsung A53", labelCode = "SAM-00012", unitNumber = "00012", categoryId = mediaId, model = "Samsung Galaxy A53", status = AssetStatus.CHECKED_OUT, location = "Media Room"))
    val a2 = assetDao.upsert(AssetEntity(name = "Tripod", labelCode = "SAM-00019", unitNumber = "00019", categoryId = mediaId, model = "Heavy Duty Tripod", status = AssetStatus.CHECKED_OUT, location = "Media Room"))

    // Past assets for Flora (h1)
    val aPast1 = assetDao.upsert(AssetEntity(name = "Wireless Mic Set", labelCode = "SAM-00005", unitNumber = "00005", categoryId = musicId, model = "Shure Wireless Mic", status = AssetStatus.AVAILABLE, location = "Stage"))
    val aPast2 = assetDao.upsert(AssetEntity(name = "Epson Projector", labelCode = "SAM-00003", unitNumber = "00003", categoryId = mediaId, model = "Epson EX9210", status = AssetStatus.AVAILABLE, location = "Media Room"))
    val aPast3 = assetDao.upsert(AssetEntity(name = "Folding Chairs (set)", labelCode = "SAM-00001", unitNumber = "00001", categoryId = adminId, model = "Plastic Folding Chairs", status = AssetStatus.AVAILABLE, location = "Storage Room"))

    // Other assets
    val a3 = assetDao.upsert(AssetEntity(name = "Stage Monitor", labelCode = "SAM-00125", unitNumber = "00125", categoryId = musicId, model = "JCB 12-inch Floor Wedge", status = AssetStatus.CHECKED_OUT, location = "Stage"))
    val a4 = assetDao.upsert(AssetEntity(name = "Guitar Amp", labelCode = "SAM-00126", unitNumber = "00126", categoryId = musicId, model = "Fender Mustang LT25", status = AssetStatus.CHECKED_OUT, location = "Band Room"))

    // 4. Assignments
    // Flora's active holding items
    assignmentDao.insert(AssignmentEntity(assetId = a1, holderId = h1, assignedAt = now - 5 * dayMs, dueDate = now + 7 * dayMs))
    assignmentDao.insert(AssignmentEntity(assetId = a2, holderId = h1, assignedAt = now - 14 * dayMs, dueDate = now - 3 * dayMs))

    // Flora's past returned items
    assignmentDao.insert(AssignmentEntity(assetId = aPast1, holderId = h1, assignedAt = now - 40 * dayMs, returnedAt = now - 23 * dayMs, returnCondition = AssetCondition.GOOD))
    assignmentDao.insert(AssignmentEntity(assetId = aPast2, holderId = h1, assignedAt = now - 75 * dayMs, returnedAt = now - 72 * dayMs, returnCondition = AssetCondition.GOOD))
    assignmentDao.insert(AssignmentEntity(assetId = aPast3, holderId = h1, assignedAt = now - 95 * dayMs, returnedAt = now - 93 * dayMs, returnCondition = AssetCondition.FAIR))

    // Other assignments
    assignmentDao.insert(AssignmentEntity(assetId = a3, holderId = h2, assignedAt = now - 2 * dayMs))
    assignmentDao.insert(AssignmentEntity(assetId = a4, holderId = h3, assignedAt = now - 10 * dayMs))
}
