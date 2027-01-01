package omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.fields.AccountNumberField;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.fields.AdditionalOrderFlagsField;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.fields.BookTypeField;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.fields.BranchIdField;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.fields.BrokerIdField;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.fields.BuySellIndicatorField;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.fields.COrdFillerField;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.fields.CloseoutFlagField;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.fields.CompetitorPeriodField;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.fields.CounterPartyBrokerIdField;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.fields.DisclosedVolumeField;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.fields.DisclosedVolumeRemainingField;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.fields.EchoBackField;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.fields.EntryDateTimeField;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.fields.GiveupFlagField;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.fields.GoodTillDateField;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.fields.LastActivityReferenceField;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.fields.LastModifiedField;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.fields.MinimumFillAonVolumeField;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.fields.MktReplayField;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.fields.ModifiedCancelledByField;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.fields.NnfFieldField;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.fields.OpenCloseField;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.fields.OrderNumberField;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.fields.OrderTypeField;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.fields.ParticipantTypeField;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.fields.PriceField;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.fields.ProClientIndicatorField;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.fields.ReasonCodeField;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.fields.ReferenceField;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.fields.SettlementPeriodField;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.fields.SettlorField;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.fields.SolicitorPeriodField;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.fields.StOrderFlagsField;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.fields.TokenNoField;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.fields.TotalVolumeRemainingField;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.fields.TraderIdField;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.fields.TriggerPriceField;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.fields.VolumeField;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.fields.VolumeFilledTodayField;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.structs.ContractDesc;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.types.Field;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.types.Message;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.types.PrintOptions;

/**
 * Represents the OrderCancelConfirmationMessage message from the DropCopy protocol.
 *
 * <p>Confirms an order cancellation, unsolicited when NSE IFSC Control cancels the order, and also sent for the partial cancellation of an IOC order; Last Modified is the cancellation time, the same as Log Time</p>
 */
public final class OrderCancelConfirmationMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 276;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Order Cancel Confirmation Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 1, 1, 7, 1, 10, 4, 51, 1, 52, 2, 55, 1, 224, 52 };

    /**
     * Not applicable for regular lot orders
     */
    private final ParticipantTypeField participantType = new ParticipantTypeField();

    /**
     * Always zero
     */
    private final CompetitorPeriodField competitorPeriod = new CompetitorPeriodField();

    /**
     * Always zero
     */
    private final SolicitorPeriodField solicitorPeriod = new SolicitorPeriodField();

    /**
     * Who modified or cancelled the order
     */
    private final ModifiedCancelledByField modifiedCancelledBy = new ModifiedCancelledByField();

    /**
     * Reason code for the give up packet
     */
    private final ReasonCodeField reasonCode = new ReasonCodeField();

    /**
     * Token number of the contract, or -1 when only the contract descriptor is validated
     */
    private final TokenNoField tokenNo = new TokenNoField();

    /**
     * Counter party broker code for a negotiated trade order
     */
    private final CounterPartyBrokerIdField counterPartyBrokerId = new CounterPartyBrokerIdField();

    /**
     * Set to blank
     */
    private final CloseoutFlagField closeoutFlag = new CloseoutFlagField();

    /**
     * Set to blank
     */
    private final OrderTypeField orderType = new OrderTypeField();

    /**
     * Order number of the approved individual order
     */
    private final OrderNumberField orderNumber = new OrderNumberField();

    /**
     * Trader account number when the order is entered on behalf of a trader, blank for a broker's own order
     */
    private final AccountNumberField accountNumber = new AccountNumberField();

    /**
     * Book the order belongs to
     */
    private final BookTypeField bookType = new BookTypeField();

    /**
     * Whether the order is a buy or a sell
     */
    private final BuySellIndicatorField buySellIndicator = new BuySellIndicatorField();

    /**
     * Quantity to be disclosed to the market
     */
    private final DisclosedVolumeField disclosedVolume = new DisclosedVolumeField();

    /**
     * Disclosed volume remaining from the original disclosed volume after trades
     */
    private final DisclosedVolumeRemainingField disclosedVolumeRemaining = new DisclosedVolumeRemainingField();

    /**
     * Total quantity remaining from the original quantity after trades
     */
    private final TotalVolumeRemainingField totalVolumeRemaining = new TotalVolumeRemainingField();

    /**
     * Order quantity
     */
    private final VolumeField volume = new VolumeField();

    /**
     * Total quantity traded in the day
     */
    private final VolumeFilledTodayField volumeFilledToday = new VolumeFilledTodayField();

    /**
     * Order price
     */
    private final PriceField price = new PriceField();

    /**
     * Trigger price, applicable only for a stop loss order
     */
    private final TriggerPriceField triggerPrice = new TriggerPriceField();

    /**
     * Date until which the GTD order is retained in the system
     */
    private final GoodTillDateField goodTillDate = new GoodTillDateField();

    /**
     * Date and time the order entered the system
     */
    private final EntryDateTimeField entryDateTime = new EntryDateTimeField();

    /**
     * Minimum fill quantity when the minimum fill attribute is set for the order
     */
    private final MinimumFillAonVolumeField minimumFillAonVolume = new MinimumFillAonVolumeField();

    /**
     * Entry date time on an order entry, then the time the order was last modified, in seconds from midnight 1 January 1980
     */
    private final LastModifiedField lastModified = new LastModifiedField();

    /**
     * Attributes of the order
     */
    private final StOrderFlagsField stOrderFlags = new StOrderFlagsField();

    /**
     * Branch number the broker belongs to
     */
    private final BranchIdField branchId = new BranchIdField();

    /**
     * User Id of the user
     */
    private final TraderIdField traderId = new TraderIdField();

    /**
     * Trading member Id
     */
    private final BrokerIdField brokerId = new BrokerIdField();

    /**
     * cOrdFiller
     */
    private final COrdFillerField cOrdFiller = new COrdFillerField();

    /**
     * Whether the trade opens or closes a position
     */
    private final OpenCloseField openClose = new OpenCloseField();

    /**
     * Id of the participant responsible for settling the trades through the custodians
     */
    private final SettlorField settlor = new SettlorField();

    /**
     * Whether the order is entered on behalf of a client or is the broker's own
     */
    private final ProClientIndicatorField proClientIndicator = new ProClientIndicatorField();

    /**
     * Number of days in a settlement cycle, currently 10
     */
    private final SettlementPeriodField settlementPeriod = new SettlementPeriodField();

    /**
     * Further attributes of the order
     */
    private final AdditionalOrderFlagsField additionalOrderFlags = new AdditionalOrderFlagsField();

    /**
     * Give up flag, A when the give up is approved
     */
    private final GiveupFlagField giveupFlag = new GiveupFlagField();

    /**
     * Reference
     */
    private final ReferenceField reference = new ReferenceField();

    /**
     * Fifteen digit unique identifier
     */
    private final NnfFieldField nnfField = new NnfFieldField();

    /**
     * Set to zero
     */
    private final MktReplayField mktReplay = new MktReplayField();

    /**
     * Sixteen character echo back field for members, which should carry the Algo Id issued by the exchange; blank for a non algo order
     */
    private final EchoBackField echoBack = new EchoBackField();

    /**
     * Unique value for the activity, currently in nanoseconds
     */
    private final LastActivityReferenceField lastActivityReference = new LastActivityReferenceField();

    /**
     * CONTRACT_DESC
     */
    private final ContractDesc contractDesc = new ContractDesc();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(List.<Field>of(participantType), List.<Field>of(competitorPeriod), List.<Field>of(solicitorPeriod), List.<Field>of(modifiedCancelledBy), List.<Field>of(reasonCode), List.<Field>of(tokenNo), contractDesc.fields(), List.<Field>of(counterPartyBrokerId), List.<Field>of(closeoutFlag), List.<Field>of(orderType), List.<Field>of(orderNumber), List.<Field>of(accountNumber), List.<Field>of(bookType), List.<Field>of(buySellIndicator), List.<Field>of(disclosedVolume), List.<Field>of(disclosedVolumeRemaining), List.<Field>of(totalVolumeRemaining), List.<Field>of(volume), List.<Field>of(volumeFilledToday), List.<Field>of(price), List.<Field>of(triggerPrice), List.<Field>of(goodTillDate), List.<Field>of(entryDateTime), List.<Field>of(minimumFillAonVolume), List.<Field>of(lastModified), List.<Field>of(stOrderFlags), List.<Field>of(branchId), List.<Field>of(traderId), List.<Field>of(brokerId), List.<Field>of(cOrdFiller), List.<Field>of(openClose), List.<Field>of(settlor), List.<Field>of(proClientIndicator), List.<Field>of(settlementPeriod), List.<Field>of(additionalOrderFlags), List.<Field>of(giveupFlag), List.<Field>of(reference), List.<Field>of(nnfField), List.<Field>of(mktReplay), List.<Field>of(echoBack), List.<Field>of(lastActivityReference)).flatMap(List::stream).toList();

    private byte[] buffer;

    private boolean decoded;

    /**
     * Not applicable for regular lot orders
     *
     * @return the ParticipantType field
     */
    public ParticipantTypeField participantType() {
        return participantType;
    }

    /**
     * Always zero
     *
     * @return the CompetitorPeriod field
     */
    public CompetitorPeriodField competitorPeriod() {
        return competitorPeriod;
    }

    /**
     * Always zero
     *
     * @return the SolicitorPeriod field
     */
    public SolicitorPeriodField solicitorPeriod() {
        return solicitorPeriod;
    }

    /**
     * Who modified or cancelled the order
     *
     * @return the ModifiedCancelledBy field
     */
    public ModifiedCancelledByField modifiedCancelledBy() {
        return modifiedCancelledBy;
    }

    /**
     * Reason code for the give up packet
     *
     * @return the ReasonCode field
     */
    public ReasonCodeField reasonCode() {
        return reasonCode;
    }

    /**
     * Token number of the contract, or -1 when only the contract descriptor is validated
     *
     * @return the TokenNo field
     */
    public TokenNoField tokenNo() {
        return tokenNo;
    }

    /**
     * Counter party broker code for a negotiated trade order
     *
     * @return the CounterPartyBrokerId field
     */
    public CounterPartyBrokerIdField counterPartyBrokerId() {
        return counterPartyBrokerId;
    }

    /**
     * Set to blank
     *
     * @return the CloseoutFlag field
     */
    public CloseoutFlagField closeoutFlag() {
        return closeoutFlag;
    }

    /**
     * Set to blank
     *
     * @return the OrderType field
     */
    public OrderTypeField orderType() {
        return orderType;
    }

    /**
     * Order number of the approved individual order
     *
     * @return the OrderNumber field
     */
    public OrderNumberField orderNumber() {
        return orderNumber;
    }

    /**
     * Trader account number when the order is entered on behalf of a trader, blank for a broker's own order
     *
     * @return the AccountNumber field
     */
    public AccountNumberField accountNumber() {
        return accountNumber;
    }

    /**
     * Book the order belongs to
     *
     * @return the BookType field
     */
    public BookTypeField bookType() {
        return bookType;
    }

    /**
     * Whether the order is a buy or a sell
     *
     * @return the BuySellIndicator field
     */
    public BuySellIndicatorField buySellIndicator() {
        return buySellIndicator;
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
     * Disclosed volume remaining from the original disclosed volume after trades
     *
     * @return the DisclosedVolumeRemaining field
     */
    public DisclosedVolumeRemainingField disclosedVolumeRemaining() {
        return disclosedVolumeRemaining;
    }

    /**
     * Total quantity remaining from the original quantity after trades
     *
     * @return the TotalVolumeRemaining field
     */
    public TotalVolumeRemainingField totalVolumeRemaining() {
        return totalVolumeRemaining;
    }

    /**
     * Order quantity
     *
     * @return the Volume field
     */
    public VolumeField volume() {
        return volume;
    }

    /**
     * Total quantity traded in the day
     *
     * @return the VolumeFilledToday field
     */
    public VolumeFilledTodayField volumeFilledToday() {
        return volumeFilledToday;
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
     * Trigger price, applicable only for a stop loss order
     *
     * @return the TriggerPrice field
     */
    public TriggerPriceField triggerPrice() {
        return triggerPrice;
    }

    /**
     * Date until which the GTD order is retained in the system
     *
     * @return the GoodTillDate field
     */
    public GoodTillDateField goodTillDate() {
        return goodTillDate;
    }

    /**
     * Date and time the order entered the system
     *
     * @return the EntryDateTime field
     */
    public EntryDateTimeField entryDateTime() {
        return entryDateTime;
    }

    /**
     * Minimum fill quantity when the minimum fill attribute is set for the order
     *
     * @return the MinimumFillAonVolume field
     */
    public MinimumFillAonVolumeField minimumFillAonVolume() {
        return minimumFillAonVolume;
    }

    /**
     * Entry date time on an order entry, then the time the order was last modified, in seconds from midnight 1 January 1980
     *
     * @return the LastModified field
     */
    public LastModifiedField lastModified() {
        return lastModified;
    }

    /**
     * Attributes of the order
     *
     * @return the StOrderFlags field
     */
    public StOrderFlagsField stOrderFlags() {
        return stOrderFlags;
    }

    /**
     * Branch number the broker belongs to
     *
     * @return the BranchId field
     */
    public BranchIdField branchId() {
        return branchId;
    }

    /**
     * User Id of the user
     *
     * @return the TraderId field
     */
    public TraderIdField traderId() {
        return traderId;
    }

    /**
     * Trading member Id
     *
     * @return the BrokerId field
     */
    public BrokerIdField brokerId() {
        return brokerId;
    }

    /**
     * cOrdFiller
     *
     * @return the COrdFiller field
     */
    public COrdFillerField cOrdFiller() {
        return cOrdFiller;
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
     * Id of the participant responsible for settling the trades through the custodians
     *
     * @return the Settlor field
     */
    public SettlorField settlor() {
        return settlor;
    }

    /**
     * Whether the order is entered on behalf of a client or is the broker's own
     *
     * @return the ProClientIndicator field
     */
    public ProClientIndicatorField proClientIndicator() {
        return proClientIndicator;
    }

    /**
     * Number of days in a settlement cycle, currently 10
     *
     * @return the SettlementPeriod field
     */
    public SettlementPeriodField settlementPeriod() {
        return settlementPeriod;
    }

    /**
     * Further attributes of the order
     *
     * @return the AdditionalOrderFlags field
     */
    public AdditionalOrderFlagsField additionalOrderFlags() {
        return additionalOrderFlags;
    }

    /**
     * Give up flag, A when the give up is approved
     *
     * @return the GiveupFlag field
     */
    public GiveupFlagField giveupFlag() {
        return giveupFlag;
    }

    /**
     * Reference
     *
     * @return the Reference field
     */
    public ReferenceField reference() {
        return reference;
    }

    /**
     * Fifteen digit unique identifier
     *
     * @return the NnfField field
     */
    public NnfFieldField nnfField() {
        return nnfField;
    }

    /**
     * Set to zero
     *
     * @return the MktReplay field
     */
    public MktReplayField mktReplay() {
        return mktReplay;
    }

    /**
     * Sixteen character echo back field for members, which should carry the Algo Id issued by the exchange; blank for a non algo order
     *
     * @return the EchoBack field
     */
    public EchoBackField echoBack() {
        return echoBack;
    }

    /**
     * Unique value for the activity, currently in nanoseconds
     *
     * @return the LastActivityReference field
     */
    public LastActivityReferenceField lastActivityReference() {
        return lastActivityReference;
    }

    /**
     * CONTRACT_DESC
     *
     * @return the ContractDesc record
     */
    public ContractDesc contractDesc() {
        return contractDesc;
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
        if (!participantType.parse(data, cursor)) {
            return false;
        }
        cursor += ParticipantTypeField.BYTE_LENGTH;
        cursor += 1; // padding
        if (!competitorPeriod.parse(data, cursor)) {
            return false;
        }
        cursor += CompetitorPeriodField.BYTE_LENGTH;
        if (!solicitorPeriod.parse(data, cursor)) {
            return false;
        }
        cursor += SolicitorPeriodField.BYTE_LENGTH;
        if (!modifiedCancelledBy.parse(data, cursor)) {
            return false;
        }
        cursor += ModifiedCancelledByField.BYTE_LENGTH;
        cursor += 1; // padding
        if (!reasonCode.parse(data, cursor)) {
            return false;
        }
        cursor += ReasonCodeField.BYTE_LENGTH;
        cursor += 4; // padding
        if (!tokenNo.parse(data, cursor)) {
            return false;
        }
        cursor += TokenNoField.BYTE_LENGTH;
        if (!contractDesc.parseFrom(data, cursor, end - 230)) {
            return false;
        }
        cursor += contractDesc.byteLength();
        if (!counterPartyBrokerId.parse(data, cursor)) {
            return false;
        }
        cursor += CounterPartyBrokerIdField.BYTE_LENGTH;
        cursor += 3; // padding
        if (!closeoutFlag.parse(data, cursor)) {
            return false;
        }
        cursor += CloseoutFlagField.BYTE_LENGTH;
        cursor += 1; // padding
        if (!orderType.parse(data, cursor)) {
            return false;
        }
        cursor += OrderTypeField.BYTE_LENGTH;
        if (!orderNumber.parse(data, cursor)) {
            return false;
        }
        cursor += OrderNumberField.BYTE_LENGTH;
        if (!accountNumber.parse(data, cursor)) {
            return false;
        }
        cursor += AccountNumberField.BYTE_LENGTH;
        if (!bookType.parse(data, cursor)) {
            return false;
        }
        cursor += BookTypeField.BYTE_LENGTH;
        if (!buySellIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += BuySellIndicatorField.BYTE_LENGTH;
        if (!disclosedVolume.parse(data, cursor)) {
            return false;
        }
        cursor += DisclosedVolumeField.BYTE_LENGTH;
        if (!disclosedVolumeRemaining.parse(data, cursor)) {
            return false;
        }
        cursor += DisclosedVolumeRemainingField.BYTE_LENGTH;
        if (!totalVolumeRemaining.parse(data, cursor)) {
            return false;
        }
        cursor += TotalVolumeRemainingField.BYTE_LENGTH;
        if (!volume.parse(data, cursor)) {
            return false;
        }
        cursor += VolumeField.BYTE_LENGTH;
        if (!volumeFilledToday.parse(data, cursor)) {
            return false;
        }
        cursor += VolumeFilledTodayField.BYTE_LENGTH;
        if (!price.parse(data, cursor)) {
            return false;
        }
        cursor += PriceField.BYTE_LENGTH;
        if (!triggerPrice.parse(data, cursor)) {
            return false;
        }
        cursor += TriggerPriceField.BYTE_LENGTH;
        if (!goodTillDate.parse(data, cursor)) {
            return false;
        }
        cursor += GoodTillDateField.BYTE_LENGTH;
        if (!entryDateTime.parse(data, cursor)) {
            return false;
        }
        cursor += EntryDateTimeField.BYTE_LENGTH;
        if (!minimumFillAonVolume.parse(data, cursor)) {
            return false;
        }
        cursor += MinimumFillAonVolumeField.BYTE_LENGTH;
        if (!lastModified.parse(data, cursor)) {
            return false;
        }
        cursor += LastModifiedField.BYTE_LENGTH;
        if (!stOrderFlags.parse(data, cursor)) {
            return false;
        }
        cursor += StOrderFlagsField.BYTE_LENGTH;
        if (!branchId.parse(data, cursor)) {
            return false;
        }
        cursor += BranchIdField.BYTE_LENGTH;
        if (!traderId.parse(data, cursor)) {
            return false;
        }
        cursor += TraderIdField.BYTE_LENGTH;
        if (!brokerId.parse(data, cursor)) {
            return false;
        }
        cursor += BrokerIdField.BYTE_LENGTH;
        if (!cOrdFiller.parse(data, cursor)) {
            return false;
        }
        cursor += COrdFillerField.BYTE_LENGTH;
        if (!openClose.parse(data, cursor)) {
            return false;
        }
        cursor += OpenCloseField.BYTE_LENGTH;
        if (!settlor.parse(data, cursor)) {
            return false;
        }
        cursor += SettlorField.BYTE_LENGTH;
        if (!proClientIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += ProClientIndicatorField.BYTE_LENGTH;
        if (!settlementPeriod.parse(data, cursor)) {
            return false;
        }
        cursor += SettlementPeriodField.BYTE_LENGTH;
        if (!additionalOrderFlags.parse(data, cursor)) {
            return false;
        }
        cursor += AdditionalOrderFlagsField.BYTE_LENGTH;
        if (!giveupFlag.parse(data, cursor)) {
            return false;
        }
        cursor += GiveupFlagField.BYTE_LENGTH;
        if (!reference.parse(data, cursor)) {
            return false;
        }
        cursor += ReferenceField.BYTE_LENGTH;
        if (!nnfField.parse(data, cursor)) {
            return false;
        }
        cursor += NnfFieldField.BYTE_LENGTH;
        if (!mktReplay.parse(data, cursor)) {
            return false;
        }
        cursor += MktReplayField.BYTE_LENGTH;
        if (!echoBack.parse(data, cursor)) {
            return false;
        }
        cursor += EchoBackField.BYTE_LENGTH;
        if (!lastActivityReference.parse(data, cursor)) {
            return false;
        }
        cursor += LastActivityReferenceField.BYTE_LENGTH;

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = participantType.encode(data, cursor);
        if (buffer != null && buffer.length >= 2) {
            System.arraycopy(buffer, 1, data, cursor, 1); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 1, (byte) 0); // padding
        }
        cursor += 1;
        cursor = competitorPeriod.encode(data, cursor);
        cursor = solicitorPeriod.encode(data, cursor);
        cursor = modifiedCancelledBy.encode(data, cursor);
        if (buffer != null && buffer.length >= 8) {
            System.arraycopy(buffer, 7, data, cursor, 1); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 1, (byte) 0); // padding
        }
        cursor += 1;
        cursor = reasonCode.encode(data, cursor);
        if (buffer != null && buffer.length >= 14) {
            System.arraycopy(buffer, 10, data, cursor, 4); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 4, (byte) 0); // padding
        }
        cursor += 4;
        cursor = tokenNo.encode(data, cursor);
        cursor = contractDesc.encode(data, cursor);
        cursor = counterPartyBrokerId.encode(data, cursor);
        if (buffer != null && buffer.length >= 54) {
            System.arraycopy(buffer, 51, data, cursor, 3); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 3, (byte) 0); // padding
        }
        cursor += 3;
        cursor = closeoutFlag.encode(data, cursor);
        if (buffer != null && buffer.length >= 56) {
            System.arraycopy(buffer, 55, data, cursor, 1); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 1, (byte) 0); // padding
        }
        cursor += 1;
        cursor = orderType.encode(data, cursor);
        cursor = orderNumber.encode(data, cursor);
        cursor = accountNumber.encode(data, cursor);
        cursor = bookType.encode(data, cursor);
        cursor = buySellIndicator.encode(data, cursor);
        cursor = disclosedVolume.encode(data, cursor);
        cursor = disclosedVolumeRemaining.encode(data, cursor);
        cursor = totalVolumeRemaining.encode(data, cursor);
        cursor = volume.encode(data, cursor);
        cursor = volumeFilledToday.encode(data, cursor);
        cursor = price.encode(data, cursor);
        cursor = triggerPrice.encode(data, cursor);
        cursor = goodTillDate.encode(data, cursor);
        cursor = entryDateTime.encode(data, cursor);
        cursor = minimumFillAonVolume.encode(data, cursor);
        cursor = lastModified.encode(data, cursor);
        cursor = stOrderFlags.encode(data, cursor);
        cursor = branchId.encode(data, cursor);
        cursor = traderId.encode(data, cursor);
        cursor = brokerId.encode(data, cursor);
        cursor = cOrdFiller.encode(data, cursor);
        cursor = openClose.encode(data, cursor);
        cursor = settlor.encode(data, cursor);
        cursor = proClientIndicator.encode(data, cursor);
        cursor = settlementPeriod.encode(data, cursor);
        cursor = additionalOrderFlags.encode(data, cursor);
        cursor = giveupFlag.encode(data, cursor);
        cursor = reference.encode(data, cursor);
        cursor = nnfField.encode(data, cursor);
        cursor = mktReplay.encode(data, cursor);
        cursor = echoBack.encode(data, cursor);
        cursor = lastActivityReference.encode(data, cursor);
        if (buffer != null && buffer.length >= 276) {
            System.arraycopy(buffer, 224, data, cursor, 52); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 52, (byte) 0); // padding
        }
        cursor += 52;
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
        contractDesc.clear();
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
            case "ParticipantType" -> Optional.of(participantType);
            case "CompetitorPeriod" -> Optional.of(competitorPeriod);
            case "SolicitorPeriod" -> Optional.of(solicitorPeriod);
            case "ModifiedCancelledBy" -> Optional.of(modifiedCancelledBy);
            case "ReasonCode" -> Optional.of(reasonCode);
            case "TokenNo" -> Optional.of(tokenNo);
            case "CounterPartyBrokerId" -> Optional.of(counterPartyBrokerId);
            case "CloseoutFlag" -> Optional.of(closeoutFlag);
            case "OrderType" -> Optional.of(orderType);
            case "OrderNumber" -> Optional.of(orderNumber);
            case "AccountNumber" -> Optional.of(accountNumber);
            case "BookType" -> Optional.of(bookType);
            case "BuySellIndicator" -> Optional.of(buySellIndicator);
            case "DisclosedVolume" -> Optional.of(disclosedVolume);
            case "DisclosedVolumeRemaining" -> Optional.of(disclosedVolumeRemaining);
            case "TotalVolumeRemaining" -> Optional.of(totalVolumeRemaining);
            case "Volume" -> Optional.of(volume);
            case "VolumeFilledToday" -> Optional.of(volumeFilledToday);
            case "Price" -> Optional.of(price);
            case "TriggerPrice" -> Optional.of(triggerPrice);
            case "GoodTillDate" -> Optional.of(goodTillDate);
            case "EntryDateTime" -> Optional.of(entryDateTime);
            case "MinimumFillAonVolume" -> Optional.of(minimumFillAonVolume);
            case "LastModified" -> Optional.of(lastModified);
            case "StOrderFlags" -> Optional.of(stOrderFlags);
            case "BranchId" -> Optional.of(branchId);
            case "TraderId" -> Optional.of(traderId);
            case "BrokerId" -> Optional.of(brokerId);
            case "COrdFiller" -> Optional.of(cOrdFiller);
            case "OpenClose" -> Optional.of(openClose);
            case "Settlor" -> Optional.of(settlor);
            case "ProClientIndicator" -> Optional.of(proClientIndicator);
            case "SettlementPeriod" -> Optional.of(settlementPeriod);
            case "AdditionalOrderFlags" -> Optional.of(additionalOrderFlags);
            case "GiveupFlag" -> Optional.of(giveupFlag);
            case "Reference" -> Optional.of(reference);
            case "NnfField" -> Optional.of(nnfField);
            case "MktReplay" -> Optional.of(mktReplay);
            case "EchoBack" -> Optional.of(echoBack);
            case "LastActivityReference" -> Optional.of(lastActivityReference);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof OrderCancelConfirmationMessage message)) {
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
        if (!(other instanceof OrderCancelConfirmationMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
