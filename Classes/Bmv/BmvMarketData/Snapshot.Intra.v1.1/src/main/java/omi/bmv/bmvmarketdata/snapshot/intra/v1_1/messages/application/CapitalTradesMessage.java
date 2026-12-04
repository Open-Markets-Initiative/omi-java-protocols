package omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.AmountField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.AuctionIndicatorField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.BuyBrokerField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.ConcertationTypeField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.InstrumentNumberField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.OperationTypeField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.PriceField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.PriceSetterField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.SellBrokerField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.SettlementField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.TradeNumberField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.TradeTimeField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.VolumeField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Field;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Message;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.types.PrintOptions;

/**
 * Represents the CapitalTradesMessage message from the Snapshot protocol.
 *
 * <p>Contains information on any BMV accepted transaction.</p>
 */
public final class CapitalTradesMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 51;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Capital Trades Message";

    /**
     * Always zero
     */
    private final InstrumentNumberField instrumentNumber = new InstrumentNumberField();

    /**
     * Time the operation was carried out
     */
    private final TradeTimeField tradeTime = new TradeTimeField();

    /**
     * Traded stocks
     */
    private final VolumeField volume = new VolumeField();

    /**
     * Operation price
     */
    private final PriceField price = new PriceField();

    /**
     * See the table of Concertation Type Catalog on the Connections and Appendix document
     */
    private final ConcertationTypeField concertationType = new ConcertationTypeField();

    /**
     * Stamp number by instrument
     */
    private final TradeNumberField tradeNumber = new TradeNumberField();

    /**
     * For value equal to 1, be taken as true; otherwise, false.
     */
    private final PriceSetterField priceSetter = new PriceSetterField();

    /**
     * See the table of Type of Operation Catalog on the Connections and Appendix document
     */
    private final OperationTypeField operationType = new OperationTypeField();

    /**
     * Amount
     */
    private final AmountField amount = new AmountField();

    /**
     * Buyers’ brokerage house short key
     */
    private final BuyBrokerField buyBroker = new BuyBrokerField();

    /**
     * Seller’s brokerage house short key
     */
    private final SellBrokerField sellBroker = new SellBrokerField();

    /**
     * See the table of Settlement Type Catalog on the Connections and Appendix document
     */
    private final SettlementField settlement = new SettlementField();

    /**
     * "P" – Opening Auction "S" – Other Auctions " " – Continuous Market "N" – Not Applicable
     */
    private final AuctionIndicatorField auctionIndicator = new AuctionIndicatorField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(instrumentNumber, tradeTime, volume, price, concertationType, tradeNumber, priceSetter, operationType, amount, buyBroker, sellBroker, settlement, auctionIndicator);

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
     * Time the operation was carried out
     *
     * @return the TradeTime field
     */
    public TradeTimeField tradeTime() {
        return tradeTime;
    }

    /**
     * Traded stocks
     *
     * @return the Volume field
     */
    public VolumeField volume() {
        return volume;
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
     * See the table of Concertation Type Catalog on the Connections and Appendix document
     *
     * @return the ConcertationType field
     */
    public ConcertationTypeField concertationType() {
        return concertationType;
    }

    /**
     * Stamp number by instrument
     *
     * @return the TradeNumber field
     */
    public TradeNumberField tradeNumber() {
        return tradeNumber;
    }

    /**
     * For value equal to 1, be taken as true; otherwise, false.
     *
     * @return the PriceSetter field
     */
    public PriceSetterField priceSetter() {
        return priceSetter;
    }

    /**
     * See the table of Type of Operation Catalog on the Connections and Appendix document
     *
     * @return the OperationType field
     */
    public OperationTypeField operationType() {
        return operationType;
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
     * Buyers’ brokerage house short key
     *
     * @return the BuyBroker field
     */
    public BuyBrokerField buyBroker() {
        return buyBroker;
    }

    /**
     * Seller’s brokerage house short key
     *
     * @return the SellBroker field
     */
    public SellBrokerField sellBroker() {
        return sellBroker;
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
        if (!tradeTime.parse(data, cursor)) {
            return false;
        }
        cursor += TradeTimeField.BYTE_LENGTH;
        if (!volume.parse(data, cursor)) {
            return false;
        }
        cursor += VolumeField.BYTE_LENGTH;
        if (!price.parse(data, cursor)) {
            return false;
        }
        cursor += PriceField.BYTE_LENGTH;
        if (!concertationType.parse(data, cursor)) {
            return false;
        }
        cursor += ConcertationTypeField.BYTE_LENGTH;
        if (!tradeNumber.parse(data, cursor)) {
            return false;
        }
        cursor += TradeNumberField.BYTE_LENGTH;
        if (!priceSetter.parse(data, cursor)) {
            return false;
        }
        cursor += PriceSetterField.BYTE_LENGTH;
        if (!operationType.parse(data, cursor)) {
            return false;
        }
        cursor += OperationTypeField.BYTE_LENGTH;
        if (!amount.parse(data, cursor)) {
            return false;
        }
        cursor += AmountField.BYTE_LENGTH;
        if (!buyBroker.parse(data, cursor)) {
            return false;
        }
        cursor += BuyBrokerField.BYTE_LENGTH;
        if (!sellBroker.parse(data, cursor)) {
            return false;
        }
        cursor += SellBrokerField.BYTE_LENGTH;
        if (!settlement.parse(data, cursor)) {
            return false;
        }
        cursor += SettlementField.BYTE_LENGTH;
        return auctionIndicator.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = instrumentNumber.encode(data, cursor);
        cursor = tradeTime.encode(data, cursor);
        cursor = volume.encode(data, cursor);
        cursor = price.encode(data, cursor);
        cursor = concertationType.encode(data, cursor);
        cursor = tradeNumber.encode(data, cursor);
        cursor = priceSetter.encode(data, cursor);
        cursor = operationType.encode(data, cursor);
        cursor = amount.encode(data, cursor);
        cursor = buyBroker.encode(data, cursor);
        cursor = sellBroker.encode(data, cursor);
        cursor = settlement.encode(data, cursor);
        cursor = auctionIndicator.encode(data, cursor);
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
            case "TradeTime" -> Optional.of(tradeTime);
            case "Volume" -> Optional.of(volume);
            case "Price" -> Optional.of(price);
            case "ConcertationType" -> Optional.of(concertationType);
            case "TradeNumber" -> Optional.of(tradeNumber);
            case "PriceSetter" -> Optional.of(priceSetter);
            case "OperationType" -> Optional.of(operationType);
            case "Amount" -> Optional.of(amount);
            case "BuyBroker" -> Optional.of(buyBroker);
            case "SellBroker" -> Optional.of(sellBroker);
            case "Settlement" -> Optional.of(settlement);
            case "AuctionIndicator" -> Optional.of(auctionIndicator);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof CapitalTradesMessage message)) {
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
        if (!(other instanceof CapitalTradesMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
