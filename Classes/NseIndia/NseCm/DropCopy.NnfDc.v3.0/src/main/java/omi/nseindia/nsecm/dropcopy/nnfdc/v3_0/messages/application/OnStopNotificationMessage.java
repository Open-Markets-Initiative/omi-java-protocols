package omi.nseindia.nsecm.dropcopy.nnfdc.v3_0.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nseindia.nsecm.dropcopy.nnfdc.v3_0.fields.AccountNumberField;
import omi.nseindia.nsecm.dropcopy.nnfdc.v3_0.fields.ActivityTimeInNanosField;
import omi.nseindia.nsecm.dropcopy.nnfdc.v3_0.fields.AlgoIdField;
import omi.nseindia.nsecm.dropcopy.nnfdc.v3_0.fields.AuctionNumberField;
import omi.nseindia.nsecm.dropcopy.nnfdc.v3_0.fields.BookTypeField;
import omi.nseindia.nsecm.dropcopy.nnfdc.v3_0.fields.BuySellField;
import omi.nseindia.nsecm.dropcopy.nnfdc.v3_0.fields.CompetitorPeriodField;
import omi.nseindia.nsecm.dropcopy.nnfdc.v3_0.fields.DisclosedVolRemainingField;
import omi.nseindia.nsecm.dropcopy.nnfdc.v3_0.fields.DisclosedVolumeField;
import omi.nseindia.nsecm.dropcopy.nnfdc.v3_0.fields.NnfFieldField;
import omi.nseindia.nsecm.dropcopy.nnfdc.v3_0.fields.OrderNumberField;
import omi.nseindia.nsecm.dropcopy.nnfdc.v3_0.fields.PanField;
import omi.nseindia.nsecm.dropcopy.nnfdc.v3_0.fields.ParticipantTypeField;
import omi.nseindia.nsecm.dropcopy.nnfdc.v3_0.fields.PriceField;
import omi.nseindia.nsecm.dropcopy.nnfdc.v3_0.fields.ProClientCharField;
import omi.nseindia.nsecm.dropcopy.nnfdc.v3_0.fields.ReasonCodeField;
import omi.nseindia.nsecm.dropcopy.nnfdc.v3_0.fields.SegmentCharField;
import omi.nseindia.nsecm.dropcopy.nnfdc.v3_0.fields.SettlementTypeField;
import omi.nseindia.nsecm.dropcopy.nnfdc.v3_0.fields.SettlorField;
import omi.nseindia.nsecm.dropcopy.nnfdc.v3_0.fields.SolicitorPeriodField;
import omi.nseindia.nsecm.dropcopy.nnfdc.v3_0.fields.StOrderFlagsField;
import omi.nseindia.nsecm.dropcopy.nnfdc.v3_0.fields.SuspendedField;
import omi.nseindia.nsecm.dropcopy.nnfdc.v3_0.fields.TokenField;
import omi.nseindia.nsecm.dropcopy.nnfdc.v3_0.fields.TotalVolRemainingField;
import omi.nseindia.nsecm.dropcopy.nnfdc.v3_0.fields.TraderIdField;
import omi.nseindia.nsecm.dropcopy.nnfdc.v3_0.fields.TriggerPriceField;
import omi.nseindia.nsecm.dropcopy.nnfdc.v3_0.fields.VolumeField;
import omi.nseindia.nsecm.dropcopy.nnfdc.v3_0.types.Field;
import omi.nseindia.nsecm.dropcopy.nnfdc.v3_0.types.Message;
import omi.nseindia.nsecm.dropcopy.nnfdc.v3_0.types.PrintOptions;

/**
 * Represents the OnStopNotificationMessage message from the DropCopy protocol.
 *
 * <p>Reports a stop loss order triggered and brought to the market</p>
 */
public final class OnStopNotificationMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 112;

    /**
     * This message's declared name.
     */
    public static final String NAME = "On Stop Notification Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 75, 1 };

    /**
     * Reason code for the order request rejection or the order being frozen
     */
    private final ReasonCodeField reasonCode = new ReasonCodeField();

    /**
     * Security identifier
     */
    private final TokenField token = new TokenField();

    /**
     * Order number of the trader's order taking part in the trade
     */
    private final OrderNumberField orderNumber = new OrderNumberField();

    /**
     * Book type the order belongs to
     */
    private final BookTypeField bookType = new BookTypeField();

    /**
     * Whether the order taking part is a buy or a sell
     */
    private final BuySellField buySell = new BuySellField();

    /**
     * Quantity to be disclosed to the market
     */
    private final DisclosedVolumeField disclosedVolume = new DisclosedVolumeField();

    /**
     * Disclosed volume remaining after the trade
     */
    private final DisclosedVolRemainingField disclosedVolRemaining = new DisclosedVolRemainingField();

    /**
     * Total quantity remaining from the original quantity after trades
     */
    private final TotalVolRemainingField totalVolRemaining = new TotalVolRemainingField();

    /**
     * Quantity of the order placed
     */
    private final VolumeField volume = new VolumeField();

    /**
     * Order price
     */
    private final PriceField price = new PriceField();

    /**
     * Price at which a stop loss order is triggered and brought to the market
     */
    private final TriggerPriceField triggerPrice = new TriggerPriceField();

    /**
     * Terms attached to the order
     */
    private final StOrderFlagsField stOrderFlags = new StOrderFlagsField();

    /**
     * Id of the user on whose behalf the order is modified or cancelled
     */
    private final TraderIdField traderId = new TraderIdField();

    /**
     * Fifteen digit unique identifier for the product, populated only on Trade Confirmation
     */
    private final NnfFieldField nnfField = new NnfFieldField();

    /**
     * Algo Id issued by the exchange, zero for a non algo order
     */
    private final AlgoIdField algoId = new AlgoIdField();

    /**
     * Activity time in nanoseconds
     */
    private final ActivityTimeInNanosField activityTimeInNanos = new ActivityTimeInNanosField();

    /**
     * Competitor time set by the exchange at the time of initiation
     */
    private final CompetitorPeriodField competitorPeriod = new CompetitorPeriodField();

    /**
     * Solicitor time set by the exchange at the time of initiation
     */
    private final SolicitorPeriodField solicitorPeriod = new SolicitorPeriodField();

    /**
     * Auction number, available when the initiation of an auction is broadcast and zero for other books
     */
    private final AuctionNumberField auctionNumber = new AuctionNumberField();

    /**
     * Whether the security is suspended
     */
    private final SuspendedField suspended = new SuspendedField();

    /**
     * Permanent Account Number
     */
    private final PanField pan = new PanField();

    /**
     * Business segment the order belongs to
     */
    private final SegmentCharField segmentChar = new SegmentCharField();

    /**
     * Initiator, competitor or solicitor order
     */
    private final ParticipantTypeField participantType = new ParticipantTypeField();

    /**
     * Account Number or client code
     */
    private final AccountNumberField accountNumber = new AccountNumberField();

    /**
     * Whether the order is a client, broker or warehousing order
     */
    private final ProClientCharField proClientChar = new ProClientCharField();

    /**
     * Settlement type of the order
     */
    private final SettlementTypeField settlementType = new SettlementTypeField();

    /**
     * Participant responsible for settling the trade through the custodian, defaulting to the Broker Code
     */
    private final SettlorField settlor = new SettlorField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(reasonCode, token, orderNumber, bookType, buySell, disclosedVolume, disclosedVolRemaining, totalVolRemaining, volume, price, triggerPrice, stOrderFlags, traderId, nnfField, algoId, activityTimeInNanos, competitorPeriod, solicitorPeriod, auctionNumber, suspended, pan, segmentChar, participantType, accountNumber, proClientChar, settlementType, settlor);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Reason code for the order request rejection or the order being frozen
     *
     * @return the ReasonCode field
     */
    public ReasonCodeField reasonCode() {
        return reasonCode;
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
     * Order number of the trader's order taking part in the trade
     *
     * @return the OrderNumber field
     */
    public OrderNumberField orderNumber() {
        return orderNumber;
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
     * Whether the order taking part is a buy or a sell
     *
     * @return the BuySell field
     */
    public BuySellField buySell() {
        return buySell;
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
     * Disclosed volume remaining after the trade
     *
     * @return the DisclosedVolRemaining field
     */
    public DisclosedVolRemainingField disclosedVolRemaining() {
        return disclosedVolRemaining;
    }

    /**
     * Total quantity remaining from the original quantity after trades
     *
     * @return the TotalVolRemaining field
     */
    public TotalVolRemainingField totalVolRemaining() {
        return totalVolRemaining;
    }

    /**
     * Quantity of the order placed
     *
     * @return the Volume field
     */
    public VolumeField volume() {
        return volume;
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
     * Price at which a stop loss order is triggered and brought to the market
     *
     * @return the TriggerPrice field
     */
    public TriggerPriceField triggerPrice() {
        return triggerPrice;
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
     * Id of the user on whose behalf the order is modified or cancelled
     *
     * @return the TraderId field
     */
    public TraderIdField traderId() {
        return traderId;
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
     * Competitor time set by the exchange at the time of initiation
     *
     * @return the CompetitorPeriod field
     */
    public CompetitorPeriodField competitorPeriod() {
        return competitorPeriod;
    }

    /**
     * Solicitor time set by the exchange at the time of initiation
     *
     * @return the SolicitorPeriod field
     */
    public SolicitorPeriodField solicitorPeriod() {
        return solicitorPeriod;
    }

    /**
     * Auction number, available when the initiation of an auction is broadcast and zero for other books
     *
     * @return the AuctionNumber field
     */
    public AuctionNumberField auctionNumber() {
        return auctionNumber;
    }

    /**
     * Whether the security is suspended
     *
     * @return the Suspended field
     */
    public SuspendedField suspended() {
        return suspended;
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
     * Business segment the order belongs to
     *
     * @return the SegmentChar field
     */
    public SegmentCharField segmentChar() {
        return segmentChar;
    }

    /**
     * Initiator, competitor or solicitor order
     *
     * @return the ParticipantType field
     */
    public ParticipantTypeField participantType() {
        return participantType;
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
     * Whether the order is a client, broker or warehousing order
     *
     * @return the ProClientChar field
     */
    public ProClientCharField proClientChar() {
        return proClientChar;
    }

    /**
     * Settlement type of the order
     *
     * @return the SettlementType field
     */
    public SettlementTypeField settlementType() {
        return settlementType;
    }

    /**
     * Participant responsible for settling the trade through the custodian, defaulting to the Broker Code
     *
     * @return the Settlor field
     */
    public SettlorField settlor() {
        return settlor;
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
        if (!reasonCode.parse(data, cursor)) {
            return false;
        }
        cursor += ReasonCodeField.BYTE_LENGTH;
        if (!token.parse(data, cursor)) {
            return false;
        }
        cursor += TokenField.BYTE_LENGTH;
        if (!orderNumber.parse(data, cursor)) {
            return false;
        }
        cursor += OrderNumberField.BYTE_LENGTH;
        if (!bookType.parse(data, cursor)) {
            return false;
        }
        cursor += BookTypeField.BYTE_LENGTH;
        if (!buySell.parse(data, cursor)) {
            return false;
        }
        cursor += BuySellField.BYTE_LENGTH;
        if (!disclosedVolume.parse(data, cursor)) {
            return false;
        }
        cursor += DisclosedVolumeField.BYTE_LENGTH;
        if (!disclosedVolRemaining.parse(data, cursor)) {
            return false;
        }
        cursor += DisclosedVolRemainingField.BYTE_LENGTH;
        if (!totalVolRemaining.parse(data, cursor)) {
            return false;
        }
        cursor += TotalVolRemainingField.BYTE_LENGTH;
        if (!volume.parse(data, cursor)) {
            return false;
        }
        cursor += VolumeField.BYTE_LENGTH;
        if (!price.parse(data, cursor)) {
            return false;
        }
        cursor += PriceField.BYTE_LENGTH;
        if (!triggerPrice.parse(data, cursor)) {
            return false;
        }
        cursor += TriggerPriceField.BYTE_LENGTH;
        if (!stOrderFlags.parse(data, cursor)) {
            return false;
        }
        cursor += StOrderFlagsField.BYTE_LENGTH;
        if (!traderId.parse(data, cursor)) {
            return false;
        }
        cursor += TraderIdField.BYTE_LENGTH;
        if (!nnfField.parse(data, cursor)) {
            return false;
        }
        cursor += NnfFieldField.BYTE_LENGTH;
        if (!algoId.parse(data, cursor)) {
            return false;
        }
        cursor += AlgoIdField.BYTE_LENGTH;
        if (!activityTimeInNanos.parse(data, cursor)) {
            return false;
        }
        cursor += ActivityTimeInNanosField.BYTE_LENGTH;
        if (!competitorPeriod.parse(data, cursor)) {
            return false;
        }
        cursor += CompetitorPeriodField.BYTE_LENGTH;
        if (!solicitorPeriod.parse(data, cursor)) {
            return false;
        }
        cursor += SolicitorPeriodField.BYTE_LENGTH;
        if (!auctionNumber.parse(data, cursor)) {
            return false;
        }
        cursor += AuctionNumberField.BYTE_LENGTH;
        if (!suspended.parse(data, cursor)) {
            return false;
        }
        cursor += SuspendedField.BYTE_LENGTH;
        cursor += 1; // padding
        if (!pan.parse(data, cursor)) {
            return false;
        }
        cursor += PanField.BYTE_LENGTH;
        if (!segmentChar.parse(data, cursor)) {
            return false;
        }
        cursor += SegmentCharField.BYTE_LENGTH;
        if (!participantType.parse(data, cursor)) {
            return false;
        }
        cursor += ParticipantTypeField.BYTE_LENGTH;
        if (!accountNumber.parse(data, cursor)) {
            return false;
        }
        cursor += AccountNumberField.BYTE_LENGTH;
        if (!proClientChar.parse(data, cursor)) {
            return false;
        }
        cursor += ProClientCharField.BYTE_LENGTH;
        if (!settlementType.parse(data, cursor)) {
            return false;
        }
        cursor += SettlementTypeField.BYTE_LENGTH;
        return settlor.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = reasonCode.encode(data, cursor);
        cursor = token.encode(data, cursor);
        cursor = orderNumber.encode(data, cursor);
        cursor = bookType.encode(data, cursor);
        cursor = buySell.encode(data, cursor);
        cursor = disclosedVolume.encode(data, cursor);
        cursor = disclosedVolRemaining.encode(data, cursor);
        cursor = totalVolRemaining.encode(data, cursor);
        cursor = volume.encode(data, cursor);
        cursor = price.encode(data, cursor);
        cursor = triggerPrice.encode(data, cursor);
        cursor = stOrderFlags.encode(data, cursor);
        cursor = traderId.encode(data, cursor);
        cursor = nnfField.encode(data, cursor);
        cursor = algoId.encode(data, cursor);
        cursor = activityTimeInNanos.encode(data, cursor);
        cursor = competitorPeriod.encode(data, cursor);
        cursor = solicitorPeriod.encode(data, cursor);
        cursor = auctionNumber.encode(data, cursor);
        cursor = suspended.encode(data, cursor);
        if (buffer != null && buffer.length >= 76) {
            System.arraycopy(buffer, 75, data, cursor, 1); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 1, (byte) 0); // padding
        }
        cursor += 1;
        cursor = pan.encode(data, cursor);
        cursor = segmentChar.encode(data, cursor);
        cursor = participantType.encode(data, cursor);
        cursor = accountNumber.encode(data, cursor);
        cursor = proClientChar.encode(data, cursor);
        cursor = settlementType.encode(data, cursor);
        cursor = settlor.encode(data, cursor);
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
            case "ReasonCode" -> Optional.of(reasonCode);
            case "Token" -> Optional.of(token);
            case "OrderNumber" -> Optional.of(orderNumber);
            case "BookType" -> Optional.of(bookType);
            case "BuySell" -> Optional.of(buySell);
            case "DisclosedVolume" -> Optional.of(disclosedVolume);
            case "DisclosedVolRemaining" -> Optional.of(disclosedVolRemaining);
            case "TotalVolRemaining" -> Optional.of(totalVolRemaining);
            case "Volume" -> Optional.of(volume);
            case "Price" -> Optional.of(price);
            case "TriggerPrice" -> Optional.of(triggerPrice);
            case "StOrderFlags" -> Optional.of(stOrderFlags);
            case "TraderId" -> Optional.of(traderId);
            case "NnfField" -> Optional.of(nnfField);
            case "AlgoId" -> Optional.of(algoId);
            case "ActivityTimeInNanos" -> Optional.of(activityTimeInNanos);
            case "CompetitorPeriod" -> Optional.of(competitorPeriod);
            case "SolicitorPeriod" -> Optional.of(solicitorPeriod);
            case "AuctionNumber" -> Optional.of(auctionNumber);
            case "Suspended" -> Optional.of(suspended);
            case "Pan" -> Optional.of(pan);
            case "SegmentChar" -> Optional.of(segmentChar);
            case "ParticipantType" -> Optional.of(participantType);
            case "AccountNumber" -> Optional.of(accountNumber);
            case "ProClientChar" -> Optional.of(proClientChar);
            case "SettlementType" -> Optional.of(settlementType);
            case "Settlor" -> Optional.of(settlor);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof OnStopNotificationMessage message)) {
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
        if (!(other instanceof OnStopNotificationMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
