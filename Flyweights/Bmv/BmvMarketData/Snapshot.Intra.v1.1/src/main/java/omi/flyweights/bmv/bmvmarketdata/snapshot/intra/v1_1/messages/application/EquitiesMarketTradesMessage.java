package omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application;

import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.enums.AuctionIndicator;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.enums.Indicator;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.enums.Origin;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.enums.Settlement;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.enums.TypeOfAgreement;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.enums.TypeOfTrading;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Codec;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Flyweight;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Message;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.TextView;

/**
 * Represents the EquitiesMarketTradesMessage message from the Snapshot protocol.
 *
 * <p>
 * Informs about any transaction which was accepted at the BMV or BIVA.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class EquitiesMarketTradesMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Equities Market Trades Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 61;

    /**
     * Where {@link #instrumentNumber()} starts, from the message's start.
     */
    public static final int INSTRUMENT_NUMBER_OFFSET = 0;

    /**
     * Where {@link #origin()} starts, from the message's start.
     */
    public static final int ORIGIN_OFFSET = 4;

    /**
     * Where {@link #timeOfTheTrade()} starts, from the message's start.
     */
    public static final int TIME_OF_THE_TRADE_OFFSET = 5;

    /**
     * Where {@link #volumeLong()} starts, from the message's start.
     */
    public static final int VOLUME_LONG_OFFSET = 13;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 21;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 8;

    /**
     * Where {@link #typeOfAgreement()} starts, from the message's start.
     */
    public static final int TYPE_OF_AGREEMENT_OFFSET = 29;

    /**
     * Where {@link #consecutiveNumberOfTheTrade()} starts, from the message's start.
     */
    public static final int CONSECUTIVE_NUMBER_OF_THE_TRADE_OFFSET = 30;

    /**
     * Where {@link #setsPrice()} starts, from the message's start.
     */
    public static final int SETS_PRICE_OFFSET = 38;

    /**
     * Where {@link #typeOfTrading()} starts, from the message's start.
     */
    public static final int TYPE_OF_TRADING_OFFSET = 39;

    /**
     * Where {@link #amount()} starts, from the message's start.
     */
    public static final int AMOUNT_OFFSET = 40;

    /**
     * The decimal places of {@link #amount()}: its raw integer is the value times ten to this power.
     */
    public static final int AMOUNT_DECIMALS = 8;

    /**
     * Where {@link #purchases()} starts, from the message's start.
     */
    public static final int PURCHASES_OFFSET = 48;

    /**
     * Where {@link #sells()} starts, from the message's start.
     */
    public static final int SELLS_OFFSET = 53;

    /**
     * Where {@link #settlement()} starts, from the message's start.
     */
    public static final int SETTLEMENT_OFFSET = 58;

    /**
     * Where {@link #auctionIndicator()} starts, from the message's start.
     */
    public static final int AUCTION_INDICATOR_OFFSET = 59;

    /**
     * Where {@link #indicator()} starts, from the message's start.
     */
    public static final int INDICATOR_OFFSET = 60;

    private final TextView purchasesView = new TextView(5, (byte) ' ', false, true);

    private final TextView sellsView = new TextView(5, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public EquitiesMarketTradesMessage() {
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
     * Time when the transaction took place
     *
     * @return the value
     */
    public long timeOfTheTrade() {
        return Codec.getLongBE(buffer, offset + TIME_OF_THE_TRADE_OFFSET);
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
     * Operation price
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongBE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * See Catalogue of Type of Agreement on the Connections and Appendix document
     *
     * @return the value, or null when the protocol declares none for {@link #typeOfAgreementRaw()}
     */
    public TypeOfAgreement typeOfAgreement() {
        return TypeOfAgreement.get(typeOfAgreementRaw());
    }

    /**
     * See Catalogue of Type of Agreement on the Connections and Appendix document
     *
     * @return the value as it was sent
     */
    public char typeOfAgreementRaw() {
        return (char) (buffer.getByte(offset + TYPE_OF_AGREEMENT_OFFSET) & 0xFF);
    }

    /**
     * Numbering stamp per instrument
     *
     * @return the value
     */
    public long consecutiveNumberOfTheTrade() {
        return Codec.getLongBE(buffer, offset + CONSECUTIVE_NUMBER_OF_THE_TRADE_OFFSET);
    }

    /**
     * If the Value is 1, it will be construed as true, in any other case it will be false.
     *
     * @return the character
     */
    public char setsPrice() {
        return (char) (buffer.getByte(offset + SETS_PRICE_OFFSET) & 0xFF);
    }

    /**
     * See Catalogue of Type of BIVA operations on the Connections and Appendix document
     *
     * @return the value, or null when the protocol declares none for {@link #typeOfTradingRaw()}
     */
    public TypeOfTrading typeOfTrading() {
        return TypeOfTrading.get(typeOfTradingRaw());
    }

    /**
     * See Catalogue of Type of BIVA operations on the Connections and Appendix document
     *
     * @return the value as it was sent
     */
    public char typeOfTradingRaw() {
        return (char) (buffer.getByte(offset + TYPE_OF_TRADING_OFFSET) & 0xFF);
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
     * Short code of the Purchasing Exchange (BMV and BIVA)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView purchases() {
        return purchasesView.wrap(buffer, offset + PURCHASES_OFFSET);
    }

    /**
     * Short code of the Purchasing Exchange (BMV and BIVA)
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long purchasesRaw() {
        return Codec.getUnsigned5BE(buffer, offset + PURCHASES_OFFSET);
    }

    /**
     * Short code of the Selling Exchange (BMV and BIVA)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView sells() {
        return sellsView.wrap(buffer, offset + SELLS_OFFSET);
    }

    /**
     * Short code of the Selling Exchange (BMV and BIVA)
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long sellsRaw() {
        return Codec.getUnsigned5BE(buffer, offset + SELLS_OFFSET);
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

    /**
     * Denotes if the execution must be reflected for the volume calculations: "N" – No, "Y" – Yes In the case of the BMV this field does not apply and will be sent blank.
     *
     * @return the value, or null when the protocol declares none for {@link #indicatorRaw()}
     */
    public Indicator indicator() {
        return Indicator.get(indicatorRaw());
    }

    /**
     * Denotes if the execution must be reflected for the volume calculations: "N" – No, "Y" – Yes In the case of the BMV this field does not apply and will be sent blank.
     *
     * @return the value as it was sent
     */
    public char indicatorRaw() {
        return (char) (buffer.getByte(offset + INDICATOR_OFFSET) & 0xFF);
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
        builder.append(", timeOfTheTrade=").append(timeOfTheTrade());
        builder.append(", volumeLong=").append(volumeLong());
        builder.append(", price=").append(price());
        TypeOfAgreement typeOfAgreement = typeOfAgreement();
        if (typeOfAgreement == null) {
            builder.append(", typeOfAgreement=").append(typeOfAgreementRaw());
        }
        else {
            builder.append(", typeOfAgreement=").append(typeOfAgreement.name());
        }
        builder.append(", consecutiveNumberOfTheTrade=").append(consecutiveNumberOfTheTrade());
        builder.append(", setsPrice=").append(setsPrice());
        TypeOfTrading typeOfTrading = typeOfTrading();
        if (typeOfTrading == null) {
            builder.append(", typeOfTrading=").append(typeOfTradingRaw());
        }
        else {
            builder.append(", typeOfTrading=").append(typeOfTrading.name());
        }
        builder.append(", amount=").append(amount());
        builder.append(", purchases=").append(purchases());
        builder.append(", sells=").append(sells());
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
        Indicator indicator = indicator();
        if (indicator == null) {
            builder.append(", indicator=").append(indicatorRaw());
        }
        else {
            builder.append(", indicator=").append(indicator.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
