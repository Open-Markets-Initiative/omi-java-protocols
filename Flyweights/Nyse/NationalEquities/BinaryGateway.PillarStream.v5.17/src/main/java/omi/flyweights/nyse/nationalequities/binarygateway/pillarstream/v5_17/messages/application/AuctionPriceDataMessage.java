package omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.messages.application;

import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.enums.ImbalanceSide;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.enums.SideOfUnpairedQty;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.types.Codec;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.types.Flyweight;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.types.Message;

/**
 * Represents the AuctionPriceDataMessage message from the BinaryGateway protocol.
 *
 * <p>
 * Provides opening, re-opening, and closing auction imbalance and DMM interest information at each eligible auction price point. Sent as part of a multi-message between GT Begin and GT End.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AuctionPriceDataMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Auction Price Data Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 42;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 0;

    /**
     * Where {@link #symbolId()} starts, from the message's start.
     */
    public static final int SYMBOL_ID_OFFSET = 8;

    /**
     * Where {@link #imbalanceSide()} starts, from the message's start.
     */
    public static final int IMBALANCE_SIDE_OFFSET = 12;

    /**
     * Where {@link #sideOfUnpairedQty()} starts, from the message's start.
     */
    public static final int SIDE_OF_UNPAIRED_QTY_OFFSET = 13;

    /**
     * Where {@link #imbalanceVolume()} starts, from the message's start.
     */
    public static final int IMBALANCE_VOLUME_OFFSET = 14;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 18;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 8;

    /**
     * Where {@link #pairedQty()} starts, from the message's start.
     */
    public static final int PAIRED_QTY_OFFSET = 26;

    /**
     * Where {@link #unpairedQty()} starts, from the message's start.
     */
    public static final int UNPAIRED_QTY_OFFSET = 30;

    /**
     * Where {@link #buyDmmAvailableQty()} starts, from the message's start.
     */
    public static final int BUY_DMM_AVAILABLE_QTY_OFFSET = 34;

    /**
     * Where {@link #sellDmmAvailableQty()} starts, from the message's start.
     */
    public static final int SELL_DMM_AVAILABLE_QTY_OFFSET = 38;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AuctionPriceDataMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Exchange application time.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * Identification number assigned to the security
     *
     * @return the value
     */
    public long symbolId() {
        return Codec.getIntLE(buffer, offset + SYMBOL_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Imbalance side enum
     *
     * @return the value, or null when the protocol declares none for {@link #imbalanceSideRaw()}
     */
    public ImbalanceSide imbalanceSide() {
        return ImbalanceSide.get(imbalanceSideRaw());
    }

    /**
     * Imbalance side enum
     *
     * @return the value as it was sent
     */
    public short imbalanceSideRaw() {
        return (short) (buffer.getByte(offset + IMBALANCE_SIDE_OFFSET) & 0xFF);
    }

    /**
     * SideOfUnpairedQty enum
     *
     * @return the value, or null when the protocol declares none for {@link #sideOfUnpairedQtyRaw()}
     */
    public SideOfUnpairedQty sideOfUnpairedQty() {
        return SideOfUnpairedQty.get(sideOfUnpairedQtyRaw());
    }

    /**
     * SideOfUnpairedQty enum
     *
     * @return the value as it was sent
     */
    public short sideOfUnpairedQtyRaw() {
        return (short) (buffer.getByte(offset + SIDE_OF_UNPAIRED_QTY_OFFSET) & 0xFF);
    }

    /**
     * Unpaired better-priced shares relative to Price, excluding DMM.
     *
     * @return the value
     */
    public long imbalanceVolume() {
        return Codec.getIntLE(buffer, offset + IMBALANCE_VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * 0.000001-999999.999999
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Paired shares at the specified Price, excluding DMM.
     *
     * @return the value
     */
    public long pairedQty() {
        return Codec.getIntLE(buffer, offset + PAIRED_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Unpaired at- and better-priced shares relative to Price, excluding DMM.
     *
     * @return the value
     */
    public long unpairedQty() {
        return Codec.getIntLE(buffer, offset + UNPAIRED_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * All buy DMM shares priced at and higher than the specified Price.
     *
     * @return the value
     */
    public long buyDmmAvailableQty() {
        return Codec.getIntLE(buffer, offset + BUY_DMM_AVAILABLE_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * All sell DMM shares priced at and lower than the specified Price.
     *
     * @return the value
     */
    public long sellDmmAvailableQty() {
        return Codec.getIntLE(buffer, offset + SELL_DMM_AVAILABLE_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactTime=").append(transactTime());
        builder.append(", symbolId=").append(symbolId());
        ImbalanceSide imbalanceSide = imbalanceSide();
        if (imbalanceSide == null) {
            builder.append(", imbalanceSide=").append(imbalanceSideRaw());
        }
        else {
            builder.append(", imbalanceSide=").append(imbalanceSide.name());
        }
        SideOfUnpairedQty sideOfUnpairedQty = sideOfUnpairedQty();
        if (sideOfUnpairedQty == null) {
            builder.append(", sideOfUnpairedQty=").append(sideOfUnpairedQtyRaw());
        }
        else {
            builder.append(", sideOfUnpairedQty=").append(sideOfUnpairedQty.name());
        }
        builder.append(", imbalanceVolume=").append(imbalanceVolume());
        builder.append(", price=").append(price());
        builder.append(", pairedQty=").append(pairedQty());
        builder.append(", unpairedQty=").append(unpairedQty());
        builder.append(", buyDmmAvailableQty=").append(buyDmmAvailableQty());
        builder.append(", sellDmmAvailableQty=").append(sellDmmAvailableQty());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
