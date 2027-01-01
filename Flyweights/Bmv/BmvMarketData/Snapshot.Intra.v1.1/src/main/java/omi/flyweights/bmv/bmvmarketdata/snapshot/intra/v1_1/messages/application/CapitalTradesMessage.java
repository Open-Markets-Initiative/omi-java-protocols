package omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application;

import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.enums.AuctionIndicator;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.enums.ConcertationType;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.enums.OperationType;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.enums.Settlement;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Codec;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Flyweight;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Message;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.TextView;

/**
 * Represents the CapitalTradesMessage message from the Snapshot protocol.
 *
 * <p>
 * Contains information on any BMV accepted transaction.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class CapitalTradesMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Capital Trades Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 51;

    /**
     * Where {@link #instrumentNumber()} starts, from the message's start.
     */
    public static final int INSTRUMENT_NUMBER_OFFSET = 0;

    /**
     * Where {@link #tradeTime()} starts, from the message's start.
     */
    public static final int TRADE_TIME_OFFSET = 4;

    /**
     * Where {@link #volume()} starts, from the message's start.
     */
    public static final int VOLUME_OFFSET = 12;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 16;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 8;

    /**
     * Where {@link #concertationType()} starts, from the message's start.
     */
    public static final int CONCERTATION_TYPE_OFFSET = 24;

    /**
     * Where {@link #tradeNumber()} starts, from the message's start.
     */
    public static final int TRADE_NUMBER_OFFSET = 25;

    /**
     * Where {@link #priceSetter()} starts, from the message's start.
     */
    public static final int PRICE_SETTER_OFFSET = 29;

    /**
     * Where {@link #operationType()} starts, from the message's start.
     */
    public static final int OPERATION_TYPE_OFFSET = 30;

    /**
     * Where {@link #amount()} starts, from the message's start.
     */
    public static final int AMOUNT_OFFSET = 31;

    /**
     * The decimal places of {@link #amount()}: its raw integer is the value times ten to this power.
     */
    public static final int AMOUNT_DECIMALS = 8;

    /**
     * Where {@link #buyBroker()} starts, from the message's start.
     */
    public static final int BUY_BROKER_OFFSET = 39;

    /**
     * Where {@link #sellBroker()} starts, from the message's start.
     */
    public static final int SELL_BROKER_OFFSET = 44;

    /**
     * Where {@link #settlement()} starts, from the message's start.
     */
    public static final int SETTLEMENT_OFFSET = 49;

    /**
     * Where {@link #auctionIndicator()} starts, from the message's start.
     */
    public static final int AUCTION_INDICATOR_OFFSET = 50;

    private final TextView buyBrokerView = new TextView(5, (byte) ' ', false, true);

    private final TextView sellBrokerView = new TextView(5, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public CapitalTradesMessage() {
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
     * Time the operation was carried out
     *
     * @return the value
     */
    public long tradeTime() {
        return Codec.getLongBE(buffer, offset + TRADE_TIME_OFFSET);
    }

    /**
     * Traded stocks
     *
     * @return the value
     */
    public int volume() {
        return Codec.getIntBE(buffer, offset + VOLUME_OFFSET);
    }

    /**
     * Operation price
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongBE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * See the table of Concertation Type Catalog on the Connections and Appendix document
     *
     * @return the value, or null when the protocol declares none for {@link #concertationTypeRaw()}
     */
    public ConcertationType concertationType() {
        return ConcertationType.get(concertationTypeRaw());
    }

    /**
     * See the table of Concertation Type Catalog on the Connections and Appendix document
     *
     * @return the value as it was sent
     */
    public char concertationTypeRaw() {
        return (char) (buffer.getByte(offset + CONCERTATION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Stamp number by instrument
     *
     * @return the value
     */
    public int tradeNumber() {
        return Codec.getIntBE(buffer, offset + TRADE_NUMBER_OFFSET);
    }

    /**
     * For value equal to 1, be taken as true; otherwise, false.
     *
     * @return the character
     */
    public char priceSetter() {
        return (char) (buffer.getByte(offset + PRICE_SETTER_OFFSET) & 0xFF);
    }

    /**
     * See the table of Type of Operation Catalog on the Connections and Appendix document
     *
     * @return the value, or null when the protocol declares none for {@link #operationTypeRaw()}
     */
    public OperationType operationType() {
        return OperationType.get(operationTypeRaw());
    }

    /**
     * See the table of Type of Operation Catalog on the Connections and Appendix document
     *
     * @return the value as it was sent
     */
    public char operationTypeRaw() {
        return (char) (buffer.getByte(offset + OPERATION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Amount
     *
     * @return the raw integer, the value times ten to the power of AMOUNT_DECIMALS
     */
    public long amount() {
        return Codec.getLongBE(buffer, offset + AMOUNT_OFFSET);
    }

    /**
     * Buyers’ brokerage house short key
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView buyBroker() {
        return buyBrokerView.wrap(buffer, offset + BUY_BROKER_OFFSET);
    }

    /**
     * Buyers’ brokerage house short key
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long buyBrokerRaw() {
        return Codec.getUnsigned5BE(buffer, offset + BUY_BROKER_OFFSET);
    }

    /**
     * Seller’s brokerage house short key
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView sellBroker() {
        return sellBrokerView.wrap(buffer, offset + SELL_BROKER_OFFSET);
    }

    /**
     * Seller’s brokerage house short key
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long sellBrokerRaw() {
        return Codec.getUnsigned5BE(buffer, offset + SELL_BROKER_OFFSET);
    }

    /**
     * See the table of Settlement Type Catalog on the Connections and Appendix document
     *
     * @return the value, or null when the protocol declares none for {@link #settlementRaw()}
     */
    public Settlement settlement() {
        return Settlement.get(settlementRaw());
    }

    /**
     * See the table of Settlement Type Catalog on the Connections and Appendix document
     *
     * @return the value as it was sent
     */
    public char settlementRaw() {
        return (char) (buffer.getByte(offset + SETTLEMENT_OFFSET) & 0xFF);
    }

    /**
     * "P" – Opening Auction "S" – Other Auctions " " – Continuous Market "N" – Not Applicable
     *
     * @return the value, or null when the protocol declares none for {@link #auctionIndicatorRaw()}
     */
    public AuctionIndicator auctionIndicator() {
        return AuctionIndicator.get(auctionIndicatorRaw());
    }

    /**
     * "P" – Opening Auction "S" – Other Auctions " " – Continuous Market "N" – Not Applicable
     *
     * @return the value as it was sent
     */
    public char auctionIndicatorRaw() {
        return (char) (buffer.getByte(offset + AUCTION_INDICATOR_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instrumentNumber=").append(instrumentNumber());
        builder.append(", tradeTime=").append(tradeTime());
        builder.append(", volume=").append(volume());
        builder.append(", price=").append(price());
        ConcertationType concertationType = concertationType();
        if (concertationType == null) {
            builder.append(", concertationType=").append(concertationTypeRaw());
        }
        else {
            builder.append(", concertationType=").append(concertationType.name());
        }
        builder.append(", tradeNumber=").append(tradeNumber());
        builder.append(", priceSetter=").append(priceSetter());
        OperationType operationType = operationType();
        if (operationType == null) {
            builder.append(", operationType=").append(operationTypeRaw());
        }
        else {
            builder.append(", operationType=").append(operationType.name());
        }
        builder.append(", amount=").append(amount());
        builder.append(", buyBroker=").append(buyBroker());
        builder.append(", sellBroker=").append(sellBroker());
        Settlement settlement = settlement();
        if (settlement == null) {
            builder.append(", settlement=").append(settlementRaw());
        }
        else {
            builder.append(", settlement=").append(settlement.name());
        }
        AuctionIndicator auctionIndicator = auctionIndicator();
        if (auctionIndicator == null) {
            builder.append(", auctionIndicator=").append(auctionIndicatorRaw());
        }
        else {
            builder.append(", auctionIndicator=").append(auctionIndicator.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
