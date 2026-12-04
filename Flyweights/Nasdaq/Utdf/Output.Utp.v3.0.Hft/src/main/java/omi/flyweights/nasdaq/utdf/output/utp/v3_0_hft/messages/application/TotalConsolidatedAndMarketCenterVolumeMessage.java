package omi.flyweights.nasdaq.utdf.output.utp.v3_0_hft.messages.application;

import omi.flyweights.nasdaq.utdf.output.utp.v3_0_hft.groups.MarketCenterVolumeGroupEntry;
import omi.flyweights.nasdaq.utdf.output.utp.v3_0_hft.groups.MarketCenterVolumeGroupList;
import omi.flyweights.nasdaq.utdf.output.utp.v3_0_hft.types.Codec;
import omi.flyweights.nasdaq.utdf.output.utp.v3_0_hft.types.Flyweight;
import omi.flyweights.nasdaq.utdf.output.utp.v3_0_hft.types.Message;

/**
 * Represents the TotalConsolidatedAndMarketCenterVolumeMessage message from the Output protocol.
 *
 * <p>
 * Fractional Total Consolidated and Market Center Volume Message. Relays intra-day cumulative consolidated share volume and per-market center volume
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TotalConsolidatedAndMarketCenterVolumeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Total Consolidated And Market Center Volume Message";

    /**
     * The least length of the message in bytes, with no Market Center Volume Group entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 10;

    /**
     * Where {@link #totalConsolidatedVolume()} starts, from the message's start.
     */
    public static final int TOTAL_CONSOLIDATED_VOLUME_OFFSET = 0;

    /**
     * The decimal places of {@link #totalConsolidatedVolume()}: its raw integer is the value times ten to this power.
     */
    public static final int TOTAL_CONSOLIDATED_VOLUME_DECIMALS = 6;

    /**
     * Where {@link #numberOfMarketCenterAttachments()} starts, from the message's start.
     */
    public static final int NUMBER_OF_MARKET_CENTER_ATTACHMENTS_OFFSET = 8;

    /**
     * Where {@link #marketCenterVolumeGroup()} starts, from the message's start.
     */
    public static final int MARKET_CENTER_VOLUME_GROUP_OFFSET = 10;

    private final MarketCenterVolumeGroupList marketCenterVolumeGroupList = new MarketCenterVolumeGroupList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TotalConsolidatedAndMarketCenterVolumeMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Market Center Volume Group entries as {@link #numberOfMarketCenterAttachments()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = MARKET_CENTER_VOLUME_GROUP_OFFSET + (long) numberOfMarketCenterAttachments() * MarketCenterVolumeGroupEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Total Consolidated Volume, 6 implied decimal places
     *
     * @return the raw integer, the value times ten to the power of TOTAL_CONSOLIDATED_VOLUME_DECIMALS
     */
    public long totalConsolidatedVolume() {
        return Codec.getLongBE(buffer, offset + TOTAL_CONSOLIDATED_VOLUME_OFFSET);
    }

    /**
     * Number of Market Center Attachments
     *
     * @return the value
     */
    public int numberOfMarketCenterAttachments() {
        return Codec.getShortBE(buffer, offset + NUMBER_OF_MARKET_CENTER_ATTACHMENTS_OFFSET) & 0xFFFF;
    }

    /**
     * Market Center Volume attachment following the Total Consolidated and Market Center Volume Message. Repeats Number of Market Center Attachments times.
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #numberOfMarketCenterAttachments()} counts
     */
    public MarketCenterVolumeGroupList marketCenterVolumeGroup() {
        return marketCenterVolumeGroupList.wrap(buffer, offset + MARKET_CENTER_VOLUME_GROUP_OFFSET, numberOfMarketCenterAttachments());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("totalConsolidatedVolume=").append(Long.toUnsignedString(totalConsolidatedVolume()));
        builder.append(", numberOfMarketCenterAttachments=").append(numberOfMarketCenterAttachments());
        builder.append(", marketCenterVolumeGroup=[");
        MarketCenterVolumeGroupList entries = marketCenterVolumeGroup();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
