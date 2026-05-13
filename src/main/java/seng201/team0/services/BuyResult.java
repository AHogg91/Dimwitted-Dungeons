package seng201.team0.services;

/**
 * Enum for determining buy result for adventurers and items for guild hall
 */
public enum BuyResult {
    /** If buying adventurer is success and added to active party */
    SUCCESSPARTY,
    /** If buying adventurer is success and added to reserve party */
    SUCCESSRESERVE,
    /** If buying an adventurer or item, and you have not enough gold */
    NOGOLD,
    /** If buying an adventurer or item and active, reserve or item storage is full*/
    FULL,
    /** If buying an item is a success and is sent to storage */
    SUCCESSITEMSTORAGE,
    /** If buying an item is a success and is applied */
    SUCCESSITEMAPPLIED
}
