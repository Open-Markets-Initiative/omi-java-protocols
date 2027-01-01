package omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.fields.AccountNumberField;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.fields.ActivityTimeInNanosField;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.fields.AlgoIdField;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.fields.BookTypeField;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.fields.BrokerIdField;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.fields.BuySellField;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.fields.DisclosedVolRemainingField;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.fields.DisclosedVolumeField;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.fields.FillNumberField;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.fields.FillPriceField;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.fields.FillQtyField;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.fields.GiveupFlagField;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.fields.NnfFieldField;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.fields.OpenCloseField;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.fields.OrderNumberField;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.fields.OriginalVolumeField;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.fields.PanField;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.fields.ParticipantField;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.fields.PriceField;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.fields.ProClientField2;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.fields.ReasonCodeField;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.fields.RemainingVolumeField;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.fields.SegmentField;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.fields.SettlorField;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.fields.StOrderFlagsField;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.fields.TokenField;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.fields.TraderNumberField;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.types.Field;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.types.Message;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.types.PrintOptions;

/**
 * Represents the TradeCancelConfirmMessage message from the DropCopy protocol.
 *
 * <p>Confirms the cancellation of a trade</p>
 */
public final class TradeCancelConfirmMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 132;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Trade Cancel Confirm Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 83, 1 };

    /**
     * Order number of the trader's order taking part in the trade
     */
    private final OrderNumberField orderNumber = new OrderNumberField();

    /**
     * Trader or user Id
     */
    private final TraderNumberField traderNumber = new TraderNumberField();

    /**
     * Whether the order taking part is a buy or a sell
     */
    private final BuySellField buySell = new BuySellField();

    /**
     * Original traded volume
     */
    private final OriginalVolumeField originalVolume = new OriginalVolumeField();

    /**
     * Quantity to be disclosed to the market
     */
    private final DisclosedVolumeField disclosedVolume = new DisclosedVolumeField();

    /**
     * Volume remaining after the trade
     */
    private final RemainingVolumeField remainingVolume = new RemainingVolumeField();

    /**
     * Disclosed volume remaining after the trade
     */
    private final DisclosedVolRemainingField disclosedVolRemaining = new DisclosedVolRemainingField();

    /**
     * Order price
     */
    private final PriceField price = new PriceField();

    /**
     * Terms attached to the order
     */
    private final StOrderFlagsField stOrderFlags = new StOrderFlagsField();

    /**
     * Trade number
     */
    private final FillNumberField fillNumber = new FillNumberField();

    /**
     * Traded volume
     */
    private final FillQtyField fillQty = new FillQtyField();

    /**
     * Price at which the order traded
     */
    private final FillPriceField fillPrice = new FillPriceField();

    /**
     * Security identifier
     */
    private final TokenField token = new TokenField();

    /**
     * Book type the order belongs to
     */
    private final BookTypeField bookType = new BookTypeField();

    /**
     * Whether the order is a client, broker or warehousing order
     */
    private final ProClientField2 proClient = new ProClientField2();

    /**
     * Algo Id issued by the exchange, zero for a non algo order
     */
    private final AlgoIdField algoId = new AlgoIdField();

    /**
     * Activity time in nanoseconds
     */
    private final ActivityTimeInNanosField activityTimeInNanos = new ActivityTimeInNanosField();

    /**
     * Fifteen digit unique identifier for the product, populated only on Trade Confirmation
     */
    private final NnfFieldField nnfField = new NnfFieldField();

    /**
     * Business segment the trade belongs to
     */
    private final SegmentField segment = new SegmentField();

    /**
     * Trading Member Id
     */
    private final BrokerIdField brokerId = new BrokerIdField();

    /**
     * Permanent Account Number
     */
    private final PanField pan = new PanField();

    /**
     * Account Number or client code
     */
    private final AccountNumberField accountNumber = new AccountNumberField();

    /**
     * Participant responsible for settling the trade through the custodian, defaulting to the Broker Code
     */
    private final SettlorField settlor = new SettlorField();

    /**
     * Give up flag, carried on the give up confirmations and blank otherwise
     */
    private final GiveupFlagField giveupFlag = new GiveupFlagField();

    /**
     * Whether the trade opens or closes a position
     */
    private final OpenCloseField openClose = new OpenCloseField();

    /**
     * Participant's name for the trade confirmation
     */
    private final ParticipantField participant = new ParticipantField();

    /**
     * Reason code for the give up packets
     */
    private final ReasonCodeField reasonCode = new ReasonCodeField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(orderNumber, traderNumber, buySell, originalVolume, disclosedVolume, remainingVolume, disclosedVolRemaining, price, stOrderFlags, fillNumber, fillQty, fillPrice, token, bookType, proClient, algoId, activityTimeInNanos, nnfField, segment, brokerId, pan, accountNumber, settlor, giveupFlag, openClose, participant, reasonCode);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Order number of the trader's order taking part in the trade
     *
     * @return the OrderNumber field
     */
    public OrderNumberField orderNumber() {
        return orderNumber;
    }

    /**
     * Trader or user Id
     *
     * @return the TraderNumber field
     */
    public TraderNumberField traderNumber() {
        return traderNumber;
    }

    /**
     * Whether the order taking part is a buy or a sell
     *
     * @return the BuySell field
     */
    public BuySellField buySell() {
        return buySell;
    }

    /**
     * Original traded volume
     *
     * @return the OriginalVolume field
     */
    public OriginalVolumeField originalVolume() {
        return originalVolume;
    }

    /**
     * Quantity to be disclosed to the market
     *
     * @return the DisclosedVolume field
     */
    public DisclosedVolumeField disclosedVolume() {
        return disclosedVolume;
    }

    /**
     * Volume remaining after the trade
     *
     * @return the RemainingVolume field
     */
    public RemainingVolumeField remainingVolume() {
        return remainingVolume;
    }

    /**
     * Disclosed volume remaining after the trade
     *
     * @return the DisclosedVolRemaining field
     */
    public DisclosedVolRemainingField disclosedVolRemaining() {
        return disclosedVolRemaining;
    }

    /**
     * Order price
     *
     * @return the Price field
     */
    public PriceField price() {
        return price;
    }

    /**
     * Terms attached to the order
     *
     * @return the StOrderFlags field
     */
    public StOrderFlagsField stOrderFlags() {
        return stOrderFlags;
    }

    /**
     * Trade number
     *
     * @return the FillNumber field
     */
    public FillNumberField fillNumber() {
        return fillNumber;
    }

    /**
     * Traded volume
     *
     * @return the FillQty field
     */
    public FillQtyField fillQty() {
        return fillQty;
    }

    /**
     * Price at which the order traded
     *
     * @return the FillPrice field
     */
    public FillPriceField fillPrice() {
        return fillPrice;
    }

    /**
     * Security identifier
     *
     * @return the Token field
     */
    public TokenField token() {
        return token;
    }

    /**
     * Book type the order belongs to
     *
     * @return the BookType field
     */
    public BookTypeField bookType() {
        return bookType;
    }

    /**
     * Whether the order is a client, broker or warehousing order
     *
     * @return the ProClient field
     */
    public ProClientField2 proClient() {
        return proClient;
    }

    /**
     * Algo Id issued by the exchange, zero for a non algo order
     *
     * @return the AlgoId field
     */
    public AlgoIdField algoId() {
        return algoId;
    }

    /**
     * Activity time in nanoseconds
     *
     * @return the ActivityTimeInNanos field
     */
    public ActivityTimeInNanosField activityTimeInNanos() {
        return activityTimeInNanos;
    }

    /**
     * Fifteen digit unique identifier for the product, populated only on Trade Confirmation
     *
     * @return the NnfField field
     */
    public NnfFieldField nnfField() {
        return nnfField;
    }

    /**
     * Business segment the trade belongs to
     *
     * @return the Segment field
     */
    public SegmentField segment() {
        return segment;
    }

    /**
     * Trading Member Id
     *
     * @return the BrokerId field
     */
    public BrokerIdField brokerId() {
        return brokerId;
    }

    /**
     * Permanent Account Number
     *
     * @return the Pan field
     */
    public PanField pan() {
        return pan;
    }

    /**
     * Account Number or client code
     *
     * @return the AccountNumber field
     */
    public AccountNumberField accountNumber() {
        return accountNumber;
    }

    /**
     * Participant responsible for settling the trade through the custodian, defaulting to the Broker Code
     *
     * @return the Settlor field
     */
    public SettlorField settlor() {
        return settlor;
    }

    /**
     * Give up flag, carried on the give up confirmations and blank otherwise
     *
     * @return the GiveupFlag field
     */
    public GiveupFlagField giveupFlag() {
        return giveupFlag;
    }

    /**
     * Whether the trade opens or closes a position
     *
     * @return the OpenClose field
     */
    public OpenCloseField openClose() {
        return openClose;
    }

    /**
     * Participant's name for the trade confirmation
     *
     * @return the Participant field
     */
    public ParticipantField participant() {
        return participant;
    }

    /**
     * Reason code for the give up packets
     *
     * @return the ReasonCode field
     */
    public ReasonCodeField reasonCode() {
        return reasonCode;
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
        return PADDING.clone();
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
        if (!orderNumber.parse(data, cursor)) {
            return false;
        }
        cursor += OrderNumberField.BYTE_LENGTH;
        if (!traderNumber.parse(data, cursor)) {
            return false;
        }
        cursor += TraderNumberField.BYTE_LENGTH;
        if (!buySell.parse(data, cursor)) {
            return false;
        }
        cursor += BuySellField.BYTE_LENGTH;
        if (!originalVolume.parse(data, cursor)) {
            return false;
        }
        cursor += OriginalVolumeField.BYTE_LENGTH;
        if (!disclosedVolume.parse(data, cursor)) {
            return false;
        }
        cursor += DisclosedVolumeField.BYTE_LENGTH;
        if (!remainingVolume.parse(data, cursor)) {
            return false;
        }
        cursor += RemainingVolumeField.BYTE_LENGTH;
        if (!disclosedVolRemaining.parse(data, cursor)) {
            return false;
        }
        cursor += DisclosedVolRemainingField.BYTE_LENGTH;
        if (!price.parse(data, cursor)) {
            return false;
        }
        cursor += PriceField.BYTE_LENGTH;
        if (!stOrderFlags.parse(data, cursor)) {
            return false;
        }
        cursor += StOrderFlagsField.BYTE_LENGTH;
        if (!fillNumber.parse(data, cursor)) {
            return false;
        }
        cursor += FillNumberField.BYTE_LENGTH;
        if (!fillQty.parse(data, cursor)) {
            return false;
        }
        cursor += FillQtyField.BYTE_LENGTH;
        if (!fillPrice.parse(data, cursor)) {
            return false;
        }
        cursor += FillPriceField.BYTE_LENGTH;
        if (!token.parse(data, cursor)) {
            return false;
        }
        cursor += TokenField.BYTE_LENGTH;
        if (!bookType.parse(data, cursor)) {
            return false;
        }
        cursor += BookTypeField.BYTE_LENGTH;
        if (!proClient.parse(data, cursor)) {
            return false;
        }
        cursor += ProClientField2.BYTE_LENGTH;
        if (!algoId.parse(data, cursor)) {
            return false;
        }
        cursor += AlgoIdField.BYTE_LENGTH;
        if (!activityTimeInNanos.parse(data, cursor)) {
            return false;
        }
        cursor += ActivityTimeInNanosField.BYTE_LENGTH;
        if (!nnfField.parse(data, cursor)) {
            return false;
        }
        cursor += NnfFieldField.BYTE_LENGTH;
        if (!segment.parse(data, cursor)) {
            return false;
        }
        cursor += SegmentField.BYTE_LENGTH;
        if (!brokerId.parse(data, cursor)) {
            return false;
        }
        cursor += BrokerIdField.BYTE_LENGTH;
        cursor += 1; // padding
        if (!pan.parse(data, cursor)) {
            return false;
        }
        cursor += PanField.BYTE_LENGTH;
        if (!accountNumber.parse(data, cursor)) {
            return false;
        }
        cursor += AccountNumberField.BYTE_LENGTH;
        if (!settlor.parse(data, cursor)) {
            return false;
        }
        cursor += SettlorField.BYTE_LENGTH;
        if (!giveupFlag.parse(data, cursor)) {
            return false;
        }
        cursor += GiveupFlagField.BYTE_LENGTH;
        if (!openClose.parse(data, cursor)) {
            return false;
        }
        cursor += OpenCloseField.BYTE_LENGTH;
        if (!participant.parse(data, cursor)) {
            return false;
        }
        cursor += ParticipantField.BYTE_LENGTH;
        return reasonCode.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = orderNumber.encode(data, cursor);
        cursor = traderNumber.encode(data, cursor);
        cursor = buySell.encode(data, cursor);
        cursor = originalVolume.encode(data, cursor);
        cursor = disclosedVolume.encode(data, cursor);
        cursor = remainingVolume.encode(data, cursor);
        cursor = disclosedVolRemaining.encode(data, cursor);
        cursor = price.encode(data, cursor);
        cursor = stOrderFlags.encode(data, cursor);
        cursor = fillNumber.encode(data, cursor);
        cursor = fillQty.encode(data, cursor);
        cursor = fillPrice.encode(data, cursor);
        cursor = token.encode(data, cursor);
        cursor = bookType.encode(data, cursor);
        cursor = proClient.encode(data, cursor);
        cursor = algoId.encode(data, cursor);
        cursor = activityTimeInNanos.encode(data, cursor);
        cursor = nnfField.encode(data, cursor);
        cursor = segment.encode(data, cursor);
        cursor = brokerId.encode(data, cursor);
        if (buffer != null && buffer.length >= 84) {
            System.arraycopy(buffer, 83, data, cursor, 1); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 1, (byte) 0); // padding
        }
        cursor += 1;
        cursor = pan.encode(data, cursor);
        cursor = accountNumber.encode(data, cursor);
        cursor = settlor.encode(data, cursor);
        cursor = giveupFlag.encode(data, cursor);
        cursor = openClose.encode(data, cursor);
        cursor = participant.encode(data, cursor);
        cursor = reasonCode.encode(data, cursor);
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
            case "OrderNumber" -> Optional.of(orderNumber);
            case "TraderNumber" -> Optional.of(traderNumber);
            case "BuySell" -> Optional.of(buySell);
            case "OriginalVolume" -> Optional.of(originalVolume);
            case "DisclosedVolume" -> Optional.of(disclosedVolume);
            case "RemainingVolume" -> Optional.of(remainingVolume);
            case "DisclosedVolRemaining" -> Optional.of(disclosedVolRemaining);
            case "Price" -> Optional.of(price);
            case "StOrderFlags" -> Optional.of(stOrderFlags);
            case "FillNumber" -> Optional.of(fillNumber);
            case "FillQty" -> Optional.of(fillQty);
            case "FillPrice" -> Optional.of(fillPrice);
            case "Token" -> Optional.of(token);
            case "BookType" -> Optional.of(bookType);
            case "ProClient" -> Optional.of(proClient);
            case "AlgoId" -> Optional.of(algoId);
            case "ActivityTimeInNanos" -> Optional.of(activityTimeInNanos);
            case "NnfField" -> Optional.of(nnfField);
            case "Segment" -> Optional.of(segment);
            case "BrokerId" -> Optional.of(brokerId);
            case "Pan" -> Optional.of(pan);
            case "AccountNumber" -> Optional.of(accountNumber);
            case "Settlor" -> Optional.of(settlor);
            case "GiveupFlag" -> Optional.of(giveupFlag);
            case "OpenClose" -> Optional.of(openClose);
            case "Participant" -> Optional.of(participant);
            case "ReasonCode" -> Optional.of(reasonCode);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof TradeCancelConfirmMessage message)) {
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
        if (!(other instanceof TradeCancelConfirmMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
