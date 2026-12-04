package omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application;

import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.enums.Origin;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.enums.TypeOfCrossTrading;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Codec;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Flyweight;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Message;

/**
 * Represents the PricevolumeIndicatorMessage message from the Snapshot protocol.
 *
 * <p>
 * Price/volume indicator for the messages coming from BIVA.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class PricevolumeIndicatorMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Pricevolume Indicator Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 38;

    /**
     * Where {@link #instrumentNumber()} starts, from the message's start.
     */
    public static final int INSTRUMENT_NUMBER_OFFSET = 0;

    /**
     * Where {@link #origin()} starts, from the message's start.
     */
    public static final int ORIGIN_OFFSET = 4;

    /**
     * Where {@link #probablePriceOfAllotment()} starts, from the message's start.
     */
    public static final int PROBABLE_PRICE_OF_ALLOTMENT_OFFSET = 5;

    /**
     * The decimal places of {@link #probablePriceOfAllotment()}: its raw integer is the value times ten to this power.
     */
    public static final int PROBABLE_PRICE_OF_ALLOTMENT_DECIMALS = 8;

    /**
     * Where {@link #volumeLong()} starts, from the message's start.
     */
    public static final int VOLUME_LONG_OFFSET = 13;

    /**
     * Where {@link #bestSellingPrice()} starts, from the message's start.
     */
    public static final int BEST_SELLING_PRICE_OFFSET = 21;

    /**
     * The decimal places of {@link #bestSellingPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int BEST_SELLING_PRICE_DECIMALS = 8;

    /**
     * Where {@link #bestPurchasingPrice()} starts, from the message's start.
     */
    public static final int BEST_PURCHASING_PRICE_OFFSET = 29;

    /**
     * The decimal places of {@link #bestPurchasingPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int BEST_PURCHASING_PRICE_DECIMALS = 8;

    /**
     * Where {@link #typeOfCrossTrading()} starts, from the message's start.
     */
    public static final int TYPE_OF_CROSS_TRADING_OFFSET = 37;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public PricevolumeIndicatorMessage() {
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
     * Always zero
     *
     * @return the value
     */
    public int instrumentNumber() {
        return Codec.getIntBE(buffer, offset + INSTRUMENT_NUMBER_OFFSET);
    }

    /**
     * Origin of the message: M (BMV), I (BIVA), A (Both)
     *
     * @return the value, or null when the protocol declares none for {@link #originRaw()}
     */
    public Origin origin() {
        return Origin.get(originRaw());
    }

    /**
     * Origin of the message: M (BMV), I (BIVA), A (Both)
     *
     * @return the value as it was sent
     */
    public char originRaw() {
        return (char) (buffer.getByte(offset + ORIGIN_OFFSET) & 0xFF);
    }

    /**
     * Probable price of allotment
     *
     * @return the raw integer, the value times ten to the power of PROBABLE_PRICE_OF_ALLOTMENT_DECIMALS
     */
    public long probablePriceOfAllotment() {
        return Codec.getLongBE(buffer, offset + PROBABLE_PRICE_OF_ALLOTMENT_OFFSET);
    }

    /**
     * Traded volume
     *
     * @return the value
     */
    public long volumeLong() {
        return Codec.getLongBE(buffer, offset + VOLUME_LONG_OFFSET);
    }

    /**
     * Best current selling price
     *
     * @return the raw integer, the value times ten to the power of BEST_SELLING_PRICE_DECIMALS
     */
    public long bestSellingPrice() {
        return Codec.getLongBE(buffer, offset + BEST_SELLING_PRICE_OFFSET);
    }

    /**
     * Best current Purchasing price
     *
     * @return the raw integer, the value times ten to the power of BEST_PURCHASING_PRICE_DECIMALS
     */
    public long bestPurchasingPrice() {
        return Codec.getLongBE(buffer, offset + BEST_PURCHASING_PRICE_OFFSET);
    }

    /**
     * O – Pre-opening, I – Intraday auction
     *
     * @return the value, or null when the protocol declares none for {@link #typeOfCrossTradingRaw()}
     */
    public TypeOfCrossTrading typeOfCrossTrading() {
        return TypeOfCrossTrading.get(typeOfCrossTradingRaw());
    }

    /**
     * O – Pre-opening, I – Intraday auction
     *
     * @return the value as it was sent
     */
    public char typeOfCrossTradingRaw() {
        return (char) (buffer.getByte(offset + TYPE_OF_CROSS_TRADING_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instrumentNumber=").append(instrumentNumber());
        Origin origin = origin();
        if (origin == null) {
            builder.append(", origin=").append(originRaw());
        }
        else {
            builder.append(", origin=").append(origin.name());
        }
        builder.append(", probablePriceOfAllotment=").append(probablePriceOfAllotment());
        builder.append(", volumeLong=").append(volumeLong());
        builder.append(", bestSellingPrice=").append(bestSellingPrice());
        builder.append(", bestPurchasingPrice=").append(bestPurchasingPrice());
        TypeOfCrossTrading typeOfCrossTrading = typeOfCrossTrading();
        if (typeOfCrossTrading == null) {
            builder.append(", typeOfCrossTrading=").append(typeOfCrossTradingRaw());
        }
        else {
            builder.append(", typeOfCrossTrading=").append(typeOfCrossTrading.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
