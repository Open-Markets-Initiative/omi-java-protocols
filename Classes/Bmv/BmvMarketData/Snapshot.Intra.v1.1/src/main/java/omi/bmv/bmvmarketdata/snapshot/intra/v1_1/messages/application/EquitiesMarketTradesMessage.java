package omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.AmountField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.AuctionIndicatorField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.ConsecutiveNumberOfTheTradeField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.IndicatorField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.InstrumentNumberField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.OriginField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.PriceField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.PurchasesField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.SellsField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.SetsPriceField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.SettlementField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.TimeOfTheTradeField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.TypeOfAgreementField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.TypeOfTradingField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.VolumeLongField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Field;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Message;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.types.PrintOptions;

/**
 * Represents the EquitiesMarketTradesMessage message from the Snapshot protocol.
 *
 * <p>Informs about any transaction which was accepted at the BMV or BIVA.</p>
 */
public final class EquitiesMarketTradesMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 61;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Equities Market Trades Message";

    /**
     * Always zero
     */
    private final InstrumentNumberField instrumentNumber = new InstrumentNumberField();

    /**
     * Origin of the message: M (BMV), I (BIVA), A (Both)
     */
    private final OriginField origin = new OriginField();

    /**
     * Time when the transaction took place
     */
    private final TimeOfTheTradeField timeOfTheTrade = new TimeOfTheTradeField();

    /**
     * Traded volume
     */
    private final VolumeLongField volumeLong = new VolumeLongField();

    /**
     * Operation price
     */
    private final PriceField price = new PriceField();

    /**
     * See Catalogue of Type of Agreement on the Connections and Appendix document
     */
    private final TypeOfAgreementField typeOfAgreement = new TypeOfAgreementField();

    /**
     * Numbering stamp per instrument
     */
    private final ConsecutiveNumberOfTheTradeField consecutiveNumberOfTheTrade = new ConsecutiveNumberOfTheTradeField();

    /**
     * If the Value is 1, it will be construed as true, in any other case it will be false.
     */
    private final SetsPriceField setsPrice = new SetsPriceField();

    /**
     * See Catalogue of Type of BIVA operations on the Connections and Appendix document
     */
    private final TypeOfTradingField typeOfTrading = new TypeOfTradingField();

    /**
     * Amount
     */
    private final AmountField amount = new AmountField();

    /**
     * Short code of the Purchasing Exchange (BMV and BIVA)
     */
    private final PurchasesField purchases = new PurchasesField();

    /**
     * Short code of the Selling Exchange (BMV and BIVA)
     */
    private final SellsField sells = new SellsField();

    /**
     * See the table of Settlement Type Catalog on the Connections and Appendix document
     */
    private final SettlementField settlement = new SettlementField();

    /**
     * "P" – Opening Auction "S" – Other Auctions " " – Continuous Market "N" – Not Applicable
     */
    private final AuctionIndicatorField auctionIndicator = new AuctionIndicatorField();

    /**
     * Denotes if the execution must be reflected for the volume calculations: "N" – No, "Y" – Yes In the case of the BMV this field does not apply and will be sent blank.
     */
    private final IndicatorField indicator = new IndicatorField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(instrumentNumber, origin, timeOfTheTrade, volumeLong, price, typeOfAgreement, consecutiveNumberOfTheTrade, setsPrice, typeOfTrading, amount, purchases, sells, settlement, auctionIndicator, indicator);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Always zero
     *
     * @return the InstrumentNumber field
     */
    public InstrumentNumberField instrumentNumber() {
        return instrumentNumber;
    }

    /**
     * Origin of the message: M (BMV), I (BIVA), A (Both)
     *
     * @return the Origin field
     */
    public OriginField origin() {
        return origin;
    }

    /**
     * Time when the transaction took place
     *
     * @return the TimeOfTheTrade field
     */
    public TimeOfTheTradeField timeOfTheTrade() {
        return timeOfTheTrade;
    }

    /**
     * Traded volume
     *
     * @return the VolumeLong field
     */
    public VolumeLongField volumeLong() {
        return volumeLong;
    }

    /**
     * Operation price
     *
     * @return the Price field
     */
    public PriceField price() {
        return price;
    }

    /**
     * See Catalogue of Type of Agreement on the Connections and Appendix document
     *
     * @return the TypeOfAgreement field
     */
    public TypeOfAgreementField typeOfAgreement() {
        return typeOfAgreement;
    }

    /**
     * Numbering stamp per instrument
     *
     * @return the ConsecutiveNumberOfTheTrade field
     */
    public ConsecutiveNumberOfTheTradeField consecutiveNumberOfTheTrade() {
        return consecutiveNumberOfTheTrade;
    }

    /**
     * If the Value is 1, it will be construed as true, in any other case it will be false.
     *
     * @return the SetsPrice field
     */
    public SetsPriceField setsPrice() {
        return setsPrice;
    }

    /**
     * See Catalogue of Type of BIVA operations on the Connections and Appendix document
     *
     * @return the TypeOfTrading field
     */
    public TypeOfTradingField typeOfTrading() {
        return typeOfTrading;
    }

    /**
     * Amount
     *
     * @return the Amount field
     */
    public AmountField amount() {
        return amount;
    }

    /**
     * Short code of the Purchasing Exchange (BMV and BIVA)
     *
     * @return the Purchases field
     */
    public PurchasesField purchases() {
        return purchases;
    }

    /**
     * Short code of the Selling Exchange (BMV and BIVA)
     *
     * @return the Sells field
     */
    public SellsField sells() {
        return sells;
    }

    /**
     * See the table of Settlement Type Catalog on the Connections and Appendix document
     *
     * @return the Settlement field
     */
    public SettlementField settlement() {
        return settlement;
    }

    /**
     * "P" – Opening Auction "S" – Other Auctions " " – Continuous Market "N" – Not Applicable
     *
     * @return the AuctionIndicator field
     */
    public AuctionIndicatorField auctionIndicator() {
        return auctionIndicator;
    }

    /**
     * Denotes if the execution must be reflected for the volume calculations: "N" – No, "Y" – Yes In the case of the BMV this field does not apply and will be sent blank.
     *
     * @return the Indicator field
     */
    public IndicatorField indicator() {
        return indicator;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Returns this message's declared padding runs, as consecutive offset and length pairs relative to the start of the message.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a message assembled from values. Use this to check a received message's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public static int[] padding() {
        return new int[0];
    }

    @Override
    public Optional<Instant> timestamp() {
        return Optional.empty();
    }

    @Override
    public boolean parseFrom(byte[] data, int offset) {
        return parseFrom(data, offset, data.length);
    }

    @Override
    public boolean parseFrom(byte[] data, int offset, int end) {
        clear();
        this.decoded = read(data, offset, end);

        int stop = Math.max(0, Math.min(data.length, offset + BYTE_LENGTH));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < BYTE_LENGTH) {
            return false;
        }

        int cursor = offset;
        if (!instrumentNumber.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentNumberField.BYTE_LENGTH;
        if (!origin.parse(data, cursor)) {
            return false;
        }
        cursor += OriginField.BYTE_LENGTH;
        if (!timeOfTheTrade.parse(data, cursor)) {
            return false;
        }
        cursor += TimeOfTheTradeField.BYTE_LENGTH;
        if (!volumeLong.parse(data, cursor)) {
            return false;
        }
        cursor += VolumeLongField.BYTE_LENGTH;
        if (!price.parse(data, cursor)) {
            return false;
        }
        cursor += PriceField.BYTE_LENGTH;
        if (!typeOfAgreement.parse(data, cursor)) {
            return false;
        }
        cursor += TypeOfAgreementField.BYTE_LENGTH;
        if (!consecutiveNumberOfTheTrade.parse(data, cursor)) {
            return false;
        }
        cursor += ConsecutiveNumberOfTheTradeField.BYTE_LENGTH;
        if (!setsPrice.parse(data, cursor)) {
            return false;
        }
        cursor += SetsPriceField.BYTE_LENGTH;
        if (!typeOfTrading.parse(data, cursor)) {
            return false;
        }
        cursor += TypeOfTradingField.BYTE_LENGTH;
        if (!amount.parse(data, cursor)) {
            return false;
        }
        cursor += AmountField.BYTE_LENGTH;
        if (!purchases.parse(data, cursor)) {
            return false;
        }
        cursor += PurchasesField.BYTE_LENGTH;
        if (!sells.parse(data, cursor)) {
            return false;
        }
        cursor += SellsField.BYTE_LENGTH;
        if (!settlement.parse(data, cursor)) {
            return false;
        }
        cursor += SettlementField.BYTE_LENGTH;
        if (!auctionIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += AuctionIndicatorField.BYTE_LENGTH;
        return indicator.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = instrumentNumber.encode(data, cursor);
        cursor = origin.encode(data, cursor);
        cursor = timeOfTheTrade.encode(data, cursor);
        cursor = volumeLong.encode(data, cursor);
        cursor = price.encode(data, cursor);
        cursor = typeOfAgreement.encode(data, cursor);
        cursor = consecutiveNumberOfTheTrade.encode(data, cursor);
        cursor = setsPrice.encode(data, cursor);
        cursor = typeOfTrading.encode(data, cursor);
        cursor = amount.encode(data, cursor);
        cursor = purchases.encode(data, cursor);
        cursor = sells.encode(data, cursor);
        cursor = settlement.encode(data, cursor);
        cursor = auctionIndicator.encode(data, cursor);
        cursor = indicator.encode(data, cursor);
        return cursor;
    }

    @Override
    public byte[] toBytes() {
        byte[] data = new byte[BYTE_LENGTH];
        encode(data, 0);
        return data;
    }

    @Override
    public void clear() {
        for (Field field : fields) {
            field.reset();
        }
        this.buffer = null;
        this.decoded = false;
    }

    @Override
    public boolean isDecoded() {
        return decoded;
    }

    @Override
    public boolean isRecognized() {
        for (Field field : fields) {
            if (!field.isRecognized()) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean isValid() {
        for (Field field : fields) {
            if (!field.isValid()) {
                return false;
            }
        }
        return isRecognized();
    }

    /**
     * Returns a copy of the bytes this message was decoded from.
     *
     * <p>A failed decode leaves behind the partial range that was available, which is what a diagnostic needs to see.</p>
     *
     * @return the message bytes, or empty when no decode has been attempted
     */
    @Override
    public Optional<byte[]> raw() {
        if (buffer == null) {
            return Optional.empty();
        }
        return Optional.of(buffer.clone());
    }

    @Override
    public Optional<Field> failedAt() {
        if (buffer == null || decoded) {
            return Optional.empty();
        }
        for (Field field : fields) {
            if (!field.isDecoded()) {
                return Optional.of(field);
            }
        }
        return Optional.empty();
    }

    @Override
    public List<Field> fields() {
        return fields;
    }

    @Override
    public Optional<Field> field(String name) {
        return switch (name) {
            case "InstrumentNumber" -> Optional.of(instrumentNumber);
            case "Origin" -> Optional.of(origin);
            case "TimeOfTheTrade" -> Optional.of(timeOfTheTrade);
            case "VolumeLong" -> Optional.of(volumeLong);
            case "Price" -> Optional.of(price);
            case "TypeOfAgreement" -> Optional.of(typeOfAgreement);
            case "ConsecutiveNumberOfTheTrade" -> Optional.of(consecutiveNumberOfTheTrade);
            case "SetsPrice" -> Optional.of(setsPrice);
            case "TypeOfTrading" -> Optional.of(typeOfTrading);
            case "Amount" -> Optional.of(amount);
            case "Purchases" -> Optional.of(purchases);
            case "Sells" -> Optional.of(sells);
            case "Settlement" -> Optional.of(settlement);
            case "AuctionIndicator" -> Optional.of(auctionIndicator);
            case "Indicator" -> Optional.of(indicator);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof EquitiesMarketTradesMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        return changed;
    }

    @Override
    public String toFormattedString(PrintOptions options) {
        StringBuilder builder = new StringBuilder();
        toFormattedString(builder, options);
        return builder.toString();
    }

    /**
     * Appends this message's formatted representation.
     *
     * <p>The identifier form renders the message name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line.</p>
     *
     * @param builder the destination
     * @param options the display options
     */
    @Override
    public void toFormattedString(StringBuilder builder, PrintOptions options) {
        if (options.identifier()) {
            builder.append(NAME);
            return;
        }

        if (options.compact()) {
            builder.append(NAME).append(" { ");
            for (int index = 0; index < fields.size(); index++) {
                if (index > 0) {
                    builder.append(", ");
                }
                fields.get(index).toFormattedString(builder, options);
            }
            builder.append(" }");
            return;
        }

        builder.append(options.prefix()).append(NAME).append(System.lineSeparator());
        PrintOptions nested = options.nested();
        for (Field field : fields) {
            builder.append(nested.prefix());
            field.toFormattedString(builder, nested);
            builder.append(System.lineSeparator());
        }
    }

    @Override
    public String toString() {
        return toFormattedString(PrintOptions.DEFAULT);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EquitiesMarketTradesMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
